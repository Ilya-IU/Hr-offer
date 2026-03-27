package com.service.service.impl;

import com.service.event.CalculationCompletedEvent;
import com.service.model.dto.response.OfferResponseDto;
import com.service.model.entity.Offer;
import com.service.repository.OfferRepository;
import com.service.service.OfferService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OfferServiceImpl implements OfferService {

    private final OfferRepository offerRepository;

    @Override
    public Offer saveOffer(CalculationCompletedEvent event) {
        log.info("Saving offer for candidate: {}", event.getCandidateId());

        Offer offer = new Offer();
        offer.setCandidateId(event.getCandidateId());
        offer.setFinalOffer(event.getRecommendedSalary());
        offer.setCalculationContext(event.getCoefficients());

        Offer savedOffer = offerRepository.save(offer);
        log.info("Offer saved with id: {}", savedOffer.getId());

        return savedOffer;
    }

    @Override
    public OfferResponseDto getOffer(String id) {
        log.info("Fetching offer with id: {}", id);

        Offer offer = offerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offer not found with id: " + id));

        return mapToResponseDto(offer);
    }

    @Override
    public List<OfferResponseDto> getHistoryByCandidate(UUID candidateId) {
        log.info("Fetching offer history for candidate: {}", candidateId);

        List<Offer> offers = offerRepository.findByCandidateIdOrderByCreatedAtDesc(candidateId);

        return offers.stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    private OfferResponseDto mapToResponseDto(Offer offer) {
        return new OfferResponseDto(
                offer.getId(),
                offer.getCandidateId(),
                offer.getFinalOffer(),
                offer.getCalculationContext(),
                offer.getCreatedAt(),
                offer.getUpdatedAt()
        );
    }
}