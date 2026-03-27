package com.service.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OfferResponseDto {
    private String id;
    private UUID candidateId;
    private BigDecimal finalOffer;
    private Map<String, Object> calculationContext;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}