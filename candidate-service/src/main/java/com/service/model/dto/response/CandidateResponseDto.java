package com.service.model.dto.response;

import com.service.model.enumeration.Level;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CandidateResponseDto {
    private UUID id;
    private String name;
    private Level level;
    private Integer experienceYears;
    private BigDecimal currentSalary;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}