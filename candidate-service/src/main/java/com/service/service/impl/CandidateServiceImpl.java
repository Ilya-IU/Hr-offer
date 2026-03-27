package com.service.service.impl;

import com.service.event.CandidateCreatedEvent;
import com.service.exeption.CandidateNotFoundException;
import com.service.exeption.InvalidCandidateDataException;
import com.service.model.dto.request.CandidateRequestDto;
import com.service.model.dto.response.CandidateResponseDto;
import com.service.model.entity.Candidate;
import com.service.repository.CandidateRepository;
import com.service.service.CandidateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;
    private final KafkaTemplate<String, CandidateCreatedEvent> kafkaTemplate;

    private static final String TOPIC_CANDIDATE_CREATED = "candidate-created";

    @Transactional
    @Override
    public CandidateResponseDto createCandidate(CandidateRequestDto requestDto) {
        log.info("Creating new candidate: {}", requestDto.getName());


        if (requestDto.getCurrentSalary().compareTo(requestDto.getCurrentSalary()) < 0) {
            throw new InvalidCandidateDataException("Salary cannot be negative");
        }

        if (requestDto.getLevel() == null) {
            throw new InvalidCandidateDataException("Level is required");
        }

        Candidate candidate = new Candidate();
        candidate.setName(requestDto.getName().trim());
        candidate.setLevel(requestDto.getLevel());
        candidate.setExperienceYears(requestDto.getExperienceYears());
        candidate.setCurrentSalary(requestDto.getCurrentSalary());

        try {
            Candidate savedCandidate = candidateRepository.save(candidate);
            log.info("Candidate saved with id: {}", savedCandidate.getId());

            CandidateCreatedEvent event = CandidateCreatedEvent.fromCandidate(savedCandidate);
            kafkaTemplate.send(TOPIC_CANDIDATE_CREATED, event);
            log.info("CandidateCreatedEvent sent to Kafka for candidate id: {}", savedCandidate.getId());

            return mapToResponseDto(savedCandidate);

        } catch (DataIntegrityViolationException e) {
            log.error("Database error while saving candidate: {}", e.getMessage());
            throw new InvalidCandidateDataException("Failed to save candidate: " + e.getMessage(), e);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public CandidateResponseDto getCandidate(UUID id) {
        log.info("Fetching candidate with id: {}", id);

        if (id == null) {
            throw new InvalidCandidateDataException("Candidate ID cannot be null");
        }

        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new CandidateNotFoundException("Candidate not found with id: " + id));

        return mapToResponseDto(candidate);
    }

    private CandidateResponseDto mapToResponseDto(Candidate candidate) {
        return new CandidateResponseDto(
                candidate.getId(),
                candidate.getName(),
                candidate.getLevel(),
                candidate.getExperienceYears(),
                candidate.getCurrentSalary(),
                candidate.getCreatedAt(),
                candidate.getUpdatedAt()
        );
    }
}