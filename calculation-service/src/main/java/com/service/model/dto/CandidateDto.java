package com.service.model.dto;

import com.service.model.enumeration.Level;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CandidateDto {
    private UUID candidateId;
    private String name;
    private Level level;
    private Integer experienceYears;
    private BigDecimal currentSalary;

}