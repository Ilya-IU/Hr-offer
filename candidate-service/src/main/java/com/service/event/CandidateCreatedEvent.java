package com.service.event;

import com.service.model.entity.Candidate;
import com.service.model.enumeration.Level;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CandidateCreatedEvent implements Serializable {

    private static final long serialVersionUID = 1L;

    private UUID candidateId;
    private String name;
    private Level level;
    private Integer experienceYears;
    private BigDecimal currentSalary;

    public static CandidateCreatedEvent fromCandidate(Candidate candidate) {
        return new CandidateCreatedEvent(
                candidate.getId(),
                candidate.getName(),
                candidate.getLevel(),
                candidate.getExperienceYears(),
                candidate.getCurrentSalary()
        );
    }
}

