package com.govcon.marketintel.spendinsights.awards.dto;

import com.govcon.marketintel.spendinsights.awards.model.SubAward;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SubAwardDto(
        Long id,
        String name,
        String uei,
        BigDecimal amount,
        LocalDateTime actionDate,
        String description
) {
    public static SubAwardDto from(SubAward entity) {
        return new SubAwardDto(
                entity.getId(),
                entity.getName(),
                entity.getUei(),
                entity.getAmount(),
                entity.getActionDate(),
                entity.getDescription()
        );
    }
}
