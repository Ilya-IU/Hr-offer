package com.service.service;

import com.service.model.dto.request.CandidateRequestDto;
import com.service.model.dto.response.CandidateResponseDto;

import java.util.UUID;

public interface CandidateService {

    CandidateResponseDto createCandidate(CandidateRequestDto requestDto);
    CandidateResponseDto getCandidate(UUID id);
}
