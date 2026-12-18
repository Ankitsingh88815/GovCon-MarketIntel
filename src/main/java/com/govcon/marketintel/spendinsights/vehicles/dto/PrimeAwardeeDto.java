package com.govcon.marketintel.spendinsights.vehicles.dto;

import com.govcon.marketintel.spendinsights.vehicles.model.PrimeAwardee;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PrimeAwardeeDto(

        Long id,
        String vehicle,
        String contract,
        String contractTitle,
        BigDecimal totalObligation,
        String recipient,
        String parentRecipient,
        String awardingAgency,
        String fundingAgency,
        String naics,
        String psc,
        LocalDate dateSigned,
        LocalDate startDate,
        LocalDate endDate,
        String solicitation

) {

    public static PrimeAwardeeDto from(PrimeAwardee e) {

        return new PrimeAwardeeDto(
                e.getId(),
                e.getVehicle(),
                e.getContract(),
                e.getContractTitle(),
                e.getTotalObligation(),
                e.getRecipient(),
                e.getParentRecipient(),
                e.getAwardingAgency(),
                e.getFundingAgency(),
                e.getNaics(),
                e.getPsc(),
                e.getDateSigned(),
                e.getStartDate(),
                e.getEndDate(),
                e.getSolicitation()
        );
    }
}
