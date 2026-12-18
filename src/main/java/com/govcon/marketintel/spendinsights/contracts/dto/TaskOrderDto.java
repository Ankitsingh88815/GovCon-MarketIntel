package com.govcon.marketintel.spendinsights.contracts.dto;

import com.govcon.marketintel.spendinsights.contracts.model.TaskOrder;
import java.math.BigDecimal;
import java.time.LocalDate;

public record TaskOrderDto(

        Long id,
        String vehicle,
        String contractNumber,
        String awardId,
        BigDecimal totalObligation,
        String parentRecipientName,
        String recipient,
        String awardingAgency,
        String fundingAgency,
        String naics,
        String psc,
        Integer subaward,
        LocalDate dateSigned,
        LocalDate startDate,
        LocalDate endDate

) {

    public static TaskOrderDto from(TaskOrder e) {

        return new TaskOrderDto(
                e.getId(),
                e.getVehicle(),
                e.getContractNumber(),
                e.getAwardId(),
                e.getTotalObligation(),
                e.getParentRecipientName(),
                e.getRecipient(),
                e.getAwardingAgency(),
                e.getFundingAgency(),
                e.getNaics(),
                e.getPsc(),
                e.getSubaward(),
                e.getDateSigned(),
                e.getStartDate(),
                e.getEndDate()
        );
    }
}
