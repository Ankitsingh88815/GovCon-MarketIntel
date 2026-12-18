package com.govcon.marketintel.spendinsights.vehicles.dto;

import com.govcon.marketintel.spendinsights.contracts.dto.TaskOrderDto;
import com.govcon.marketintel.spendinsights.vehicles.model.Vehicle;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record VehicleDto(
        Long id,
        String contractKey,
        String contractTitle,
        BigDecimal totalObligation,
        Long awardingAgencyId,
        String awardingAgencyName,
        Long fundingAgencyId,
        String fundingAgencyName,
        BigDecimal ceilingAmount,
        Integer totalContracts,
        Integer totalAwards,
        LocalDate startDate,
        LocalDate endDate,
        String naics,
        String psc,
        String setAside,

        // Task Orders
        List<TaskOrderDto> taskOrders,

        // Prime Awardees
        List<PrimeAwardeeDto> primeAwardees
) {

    public static VehicleDto from(Vehicle e) {

        List<TaskOrderDto> taskOrderDtos =
                e.getTaskOrders() == null
                        ? List.of()
                        : e.getTaskOrders().stream()
                            .map(TaskOrderDto::from)
                            .toList();

        List<PrimeAwardeeDto> primeAwardeeDtos =
                e.getPrimeAwardees() == null
                        ? List.of()
                        : e.getPrimeAwardees().stream()
                            .map(PrimeAwardeeDto::from)
                            .toList();

        return new VehicleDto(
                e.getId(),
                e.getContractKey(),
                e.getContractTitle(),
                e.getTotalObligation(),
                e.getAwardingAgencyId(),
                e.getAwardingAgencyName(),
                e.getFundingAgencyId(),
                e.getFundingAgencyName(),
                e.getCeilingAmount(),
                e.getTotalContracts(),
                e.getTotalAwards(),
                e.getStartDate(),
                e.getEndDate(),
                e.getNaics(),
                e.getPsc(),
                e.getSetAside(),
                taskOrderDtos,
                primeAwardeeDtos
        );
    }
}