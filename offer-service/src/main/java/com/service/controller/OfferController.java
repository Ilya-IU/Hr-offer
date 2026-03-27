package com.service.controller;

import com.service.model.dto.response.OfferResponseDto;
import com.service.service.OfferService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/offers")
@RequiredArgsConstructor
public class OfferController {

    private final OfferService offerService;

    @GetMapping("/{id}")
    public ResponseEntity<OfferResponseDto> getOffer(@PathVariable String id) {
        log.info("GET /api/offers/{}", id);

        OfferResponseDto response = offerService.getOffer(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/history")
    public ResponseEntity<List<OfferResponseDto>> getHistoryByCandidate(
            @RequestParam UUID candidateId) {
        log.info("GET /api/offers/history?candidateId={}", candidateId);

        List<OfferResponseDto> history = offerService.getHistoryByCandidate(candidateId);

        return ResponseEntity.ok(history);
    }
}
