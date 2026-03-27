package com.service.controller;

import com.service.model.dto.request.CandidateRequestDto;
import com.service.model.dto.response.CandidateResponseDto;
import com.service.service.CandidateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService candidateService;

    @PostMapping
    public ResponseEntity<CandidateResponseDto> createCandidate(@Valid @RequestBody CandidateRequestDto requestDto) {

        return ResponseEntity.ok(candidateService.createCandidate(requestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CandidateResponseDto> getCandidate(@PathVariable UUID id) {


        return ResponseEntity.ok(candidateService.getCandidate(id));
    }
}
