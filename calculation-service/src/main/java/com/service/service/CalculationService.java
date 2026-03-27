package com.service.service;

import com.service.event.CalculationCompletedEvent;
import com.service.model.dto.CandidateDto;

public interface CalculationService {

    CalculationCompletedEvent calculateOffer(CandidateDto candidate);
}
