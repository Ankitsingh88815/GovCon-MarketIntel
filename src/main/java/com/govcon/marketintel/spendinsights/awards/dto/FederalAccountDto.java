package com.govcon.marketintel.spendinsights.awards.dto;

import com.govcon.marketintel.spendinsights.awards.model.FederalAccount;
import java.math.BigDecimal;

public record FederalAccountDto(
        Long id,
        String federalAccount,
        BigDecimal obligatedAmount,
        BigDecimal percentageOfTotal,
        String fundingAgency
) {

    public static FederalAccountDto from(FederalAccount e) {

        return new FederalAccountDto(
                e.getId(),
                e.getFederalAccount(),
                e.getObligatedAmount(),
                e.getPercentageOfTotal(),
                e.getFundingAgency()
        );
    }
}
