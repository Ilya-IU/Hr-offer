package com.service.service.impl;

import com.service.event.CalculationCompletedEvent;
import com.service.exeption.CalculationException;
import com.service.model.dto.CandidateDto;
import com.service.model.enumeration.Level;
import com.service.service.CalculationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CalculationServiceImpl implements CalculationService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final KafkaTemplate<String, CalculationCompletedEvent> kafkaTemplate;

    private static final String TOPIC_CALCULATION_COMPLETED = "calculation-completed";

    @Override
    public CalculationCompletedEvent calculateOffer(CandidateDto candidate) {

        validateCandidate(candidate);

        String cacheKey = "calculation:" + candidate.getCandidateId();


        if (Boolean.TRUE.equals(redisTemplate.hasKey(cacheKey))) {
            log.info("Calculation already done for candidate: {}", candidate.getCandidateId());
            return null;
        }

        try {
            log.info("Calculating offer for candidate: {} ({}), experience: {} years",
                    candidate.getName(), candidate.getLevel(), candidate.getExperienceYears());


            double experienceCoeff = calculateExperienceCoefficient(candidate.getExperienceYears());
            double levelCoeff = calculateLevelCoefficient(candidate.getLevel());


            Map<String, Object> coefficients = new HashMap<>();
            coefficients.put("experienceCoefficient", experienceCoeff);
            coefficients.put("levelCoefficient", levelCoeff);
            coefficients.put("baseSalary", candidate.getCurrentSalary());


            BigDecimal recommendedSalary = candidate.getCurrentSalary()
                    .multiply(BigDecimal.valueOf(experienceCoeff))
                    .multiply(BigDecimal.valueOf(levelCoeff))
                    .setScale(2, RoundingMode.HALF_UP);

            log.info("Calculated recommended salary: {} (was: {})",
                    recommendedSalary, candidate.getCurrentSalary());


            redisTemplate.opsForHash().putAll(cacheKey, coefficients);
            redisTemplate.expire(cacheKey, Duration.ofHours(1));


            CalculationCompletedEvent event = new CalculationCompletedEvent(
                    candidate.getCandidateId(),
                    recommendedSalary,
                    coefficients
            );


            kafkaTemplate.send(TOPIC_CALCULATION_COMPLETED, event);
            log.info("CalculationCompletedEvent sent to Kafka for candidate: {}", candidate.getCandidateId());

            return event;

        } catch (Exception e) {
            log.error("Error calculating offer for candidate: {}", candidate.getCandidateId(), e);
            throw new CalculationException("Failed to calculate offer: " + e.getMessage(), e);
        }
    }

    private void validateCandidate(CandidateDto candidate) {
        if (candidate == null) {
            throw new CalculationException("Candidate data cannot be null");
        }

        if (candidate.getCandidateId() == null) {
            throw new CalculationException("Candidate ID cannot be null");
        }

        if (candidate.getCurrentSalary() == null) {
            throw new CalculationException("Current salary is required");
        }

        if (candidate.getCurrentSalary().compareTo(BigDecimal.ZERO) <= 0) {
            throw new CalculationException("Current salary must be positive");
        }

        if (candidate.getExperienceYears() < 0) {
            throw new CalculationException("Experience years cannot be negative");
        }

        if (candidate.getExperienceYears() > 50) {
            throw new CalculationException("Experience years cannot exceed 50");
        }

        if (candidate.getLevel() == null) {
            throw new CalculationException("Level is required");
        }

        if (candidate.getName() == null || candidate.getName().trim().isEmpty()) {
            throw new CalculationException("Candidate name is required");
        }
    }

    private double calculateExperienceCoefficient(int years) {
        if (years < 1) return 0.8;
        if (years <= 2) return 1.0;
        if (years <= 5) return 1.2;
        if (years <= 8) return 1.4;
        return 1.6;
    }

    private double calculateLevelCoefficient(Level level) {
        switch (level) {
            case JUNIOR: return 0.7;
            case MIDDLE: return 1.0;
            case SENIOR: return 1.5;
            default: return 1.0;
        }
    }
}