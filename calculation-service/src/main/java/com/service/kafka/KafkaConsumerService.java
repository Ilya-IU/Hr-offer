package com.service.kafka;

import com.service.event.CalculationCompletedEvent;
import com.service.event.CandidateCreatedEvent;
import com.service.model.dto.CandidateDto;
import com.service.service.CalculationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaConsumerService {

    private final CalculationService calculationService;

    @KafkaListener(
            topics = "candidate-created",
            groupId = "calculation-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleCandidateCreated(@Payload CandidateCreatedEvent event) {
        try {
            log.info("Received candidate created event: {} ({})",
                    event.getName(), event.getCandidateId());

            CandidateDto candidateDto = new CandidateDto();
            candidateDto.setCandidateId(event.getCandidateId());
            candidateDto.setName(event.getName());
            candidateDto.setLevel(event.getLevel());
            candidateDto.setExperienceYears(event.getExperienceYears());
            candidateDto.setCurrentSalary(event.getCurrentSalary());

            CalculationCompletedEvent result = calculationService.calculateOffer(candidateDto);

            if (result != null) {
                log.info("Successfully processed candidate: {}", event.getCandidateId());
            }

        } catch (Exception e) {
            log.error("Error processing candidate: {}", event.getCandidateId(), e);
        }
    }
}