package com.service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalculationCompletedEvent implements Serializable {

    private static final long serialVersionUID = 1L;

    private UUID candidateId;
    private BigDecimal recommendedSalary;
    private Map<String, Object> coefficients;
}
