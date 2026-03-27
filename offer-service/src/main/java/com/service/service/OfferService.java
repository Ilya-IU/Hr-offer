package com.service.service;

import com.service.event.CalculationCompletedEvent;
import com.service.model.dto.response.OfferResponseDto;
import com.service.model.entity.Offer;

import java.util.List;
import java.util.UUID;

public interface OfferService {
    Offer saveOffer(CalculationCompletedEvent event);
    OfferResponseDto getOffer(String id);
    List<OfferResponseDto> getHistoryByCandidate(UUID candidateId);
}
