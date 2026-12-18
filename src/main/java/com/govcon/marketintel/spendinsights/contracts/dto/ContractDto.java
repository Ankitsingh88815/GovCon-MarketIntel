package com.govcon.marketintel.spendinsights.contracts.dto;

import com.govcon.marketintel.spendinsights.contracts.model.Contract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record ContractDto(

        // Existing fields
        Long id,
        String contractNumber,
        String contractTitle,
        String vehicleKey,
        Long vehicleId,
        BigDecimal totalObligation,
        Long recipientId,
        String recipientName,
        Long parentRecipientId,
        String parentRecipientName,
        Long awardingAgencyId,
        String awardingAgencyName,
        Long fundingAgencyId,
        String fundingAgencyName,
        String naics,
        String psc,
        LocalDate dateSigned,
        LocalDate startDate,
        LocalDate endDate,
        String solicitationNumber,
        Long solicitationId,

        // Award identification
        String awardOrIdvFlag,
        String category,
        String contractKey,
        String apiAwardId,
        String generatedUniqueAwardId,
        String type,
        String typeDescription,
        String idvType,
        String idvTypeDescription,
        String typeOfIdc,
        String typeOfIdcDescription,

        // Awarding agency
        String awardingAgencyOfficeName,
        String awardingAgencySubtierCode,
        Long awardingAgencySubtierOrgKey,
        String awardingAgencyToptierCode,
        String awardingSubAgencyName,
        Long awardingToptierAgencyOrgKey,

        // Funding agency
        String fundingAgencyOfficeName,
        String fundingAgencySubtierCode,
        Long fundingAgencySubtierOrgKey,
        String fundingAgencyToptierCode,
        Long fundingAgencyToptierOrgKey,
        String fundingSubAgencyName,

        // Financial information
        BigDecimal baseAndAllOptions,
        BigDecimal baseExercisedOptions,
        Integer numberOfActions,
        Integer numberOfOffersReceived,
        Integer subawardCount,

        // Recipient information
        String cageCode,
        String recipientUei,
        String recipientUniqueId,
        String recipientDoingBusinessAsName,
        String recipientParentUei,
        String parentRecipientUniqueId,

        // Dates
        LocalDateTime lastModifiedDate,

        // Competition and pricing
        String costOrPricingData,
        String costOrPricingDataCode,
        String extentCompeted,
        String solicitationProcedures,
        String solicitationProcedureDescription,
        String typeOfContractPricing,
        String typeOfContractPricingCode,

        // Contract classifications
        String multiYearContract,
        String multiYearContractCode,
        String typeOfSetAside,
        String typeOfSetAsideCode,
        String dodAcquisitionProgramCode,
        String dodAcquisitionProgramDescription,
        String programAcronym,
        String itCommercialItemCategoryCode,

        // Geographic information
        String cityCode,
        String cityName,
        String congressionalCode,
        String countryCode,
        String countryName,
        String locationCountryCode,
        String stateCode,
        String stateName,

        // NAICS and product/service classification
        String naicsDescription,
        String productOrServiceCode,
        String productOrServiceCodeDescription,

        // Parent contract and solicitation information
        String parentAwardPiid,
        String solicitationIdentifier,

        // Description
        String description,
        String competitor,

        // Task Orders
        List<TaskOrderDto> taskOrders

) {

    public static ContractDto from(Contract e) {

        List<TaskOrderDto> taskOrderDtos =
                e.getTaskOrders() == null
                        ? List.of()
                        : e.getTaskOrders().stream()
                            .map(TaskOrderDto::from)
                            .toList();

        return new ContractDto(

                // Existing fields
                e.getId(),
                e.getContractNumber(),
                e.getContractTitle(),
                e.getVehicleKey(),
                e.getVehicleId(),
                e.getTotalObligation(),
                e.getRecipientId(),
                e.getRecipientName(),
                e.getParentRecipientId(),
                e.getParentRecipientName(),
                e.getAwardingAgencyId(),
                e.getAwardingAgencyName(),
                e.getFundingAgencyId(),
                e.getFundingAgencyName(),
                e.getNaics(),
                e.getPsc(),
                e.getDateSigned(),
                e.getStartDate(),
                e.getEndDate(),
                e.getSolicitationNumber(),
                e.getSolicitationId(),

                // Award identification
                e.getAwardOrIdvFlag(),
                e.getCategory(),
                e.getContractKey(),
                e.getApiAwardId(),
                e.getGeneratedUniqueAwardId(),
                e.getType(),
                e.getTypeDescription(),
                e.getIdvType(),
                e.getIdvTypeDescription(),
                e.getTypeOfIdc(),
                e.getTypeOfIdcDescription(),

                // Awarding agency
                e.getAwardingAgencyOfficeName(),
                e.getAwardingAgencySubtierCode(),
                e.getAwardingAgencySubtierOrgKey(),
                e.getAwardingAgencyToptierCode(),
                e.getAwardingSubAgencyName(),
                e.getAwardingToptierAgencyOrgKey(),

                // Funding agency
                e.getFundingAgencyOfficeName(),
                e.getFundingAgencySubtierCode(),
                e.getFundingAgencySubtierOrgKey(),
                e.getFundingAgencyToptierCode(),
                e.getFundingAgencyToptierOrgKey(),
                e.getFundingSubAgencyName(),

                // Financial information
                e.getBaseAndAllOptions(),
                e.getBaseExercisedOptions(),
                e.getNumberOfActions(),
                e.getNumberOfOffersReceived(),
                e.getSubawardCount(),

                // Recipient information
                e.getCageCode(),
                e.getRecipientUei(),
                e.getRecipientUniqueId(),
                e.getRecipientDoingBusinessAsName(),
                e.getRecipientParentUei(),
                e.getParentRecipientUniqueId(),

                // Dates
                e.getLastModifiedDate(),

                // Competition and pricing
                e.getCostOrPricingData(),
                e.getCostOrPricingDataCode(),
                e.getExtentCompeted(),
                e.getSolicitationProcedures(),
                e.getSolicitationProcedureDescription(),
                e.getTypeOfContractPricing(),
                e.getTypeOfContractPricingCode(),

                // Contract classifications
                e.getMultiYearContract(),
                e.getMultiYearContractCode(),
                e.getTypeOfSetAside(),
                e.getTypeOfSetAsideCode(),
                e.getDodAcquisitionProgramCode(),
                e.getDodAcquisitionProgramDescription(),
                e.getProgramAcronym(),
                e.getItCommercialItemCategoryCode(),

                // Geographic information
                e.getCityCode(),
                e.getCityName(),
                e.getCongressionalCode(),
                e.getCountryCode(),
                e.getCountryName(),
                e.getLocationCountryCode(),
                e.getStateCode(),
                e.getStateName(),

                // NAICS and product/service classification
                e.getNaicsDescription(),
                e.getProductOrServiceCode(),
                e.getProductOrServiceCodeDescription(),

                // Parent contract and solicitation information
                e.getParentAwardPiid(),
                e.getSolicitationIdentifier(),

                // Description
                e.getDescription(),
                e.getCompetitor(),

                // Task Orders
                taskOrderDtos
        );
    }
}