
package com.govcon.marketintel.spendinsights.awards.dto;

import com.govcon.marketintel.spendinsights.awards.model.Award;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record AwardDto(
        Long id,
        String awardId,
        String contractNumber,
        Long contractId,
        String vehicleKey,
        Long vehicleId,
        BigDecimal totalObligation,
        Long parentRecipientId,
        String parentRecipientName,
        Long recipientId,
        String recipientName,
        Long awardingAgencyId,
        String awardingAgencyName,
        Long fundingAgencyId,
        String fundingAgencyName,
        String awardingOfficeName,
        String fundingOfficeName,
        String naics,
        String psc,
        Integer subawardCount,
        LocalDate dateSigned,
        LocalDate startDate,
        LocalDate endDate,
        String contractTitle,

        // Additional API fields
        LocalDate actionDate,
        String awardType,
        Long awardingOfficeAgencyOrgKey,
        String awardingOfficeCode,
        String awardingSubtierAgencyCode,
        String awardingSubtierAgencyName,
        Long awardingSubtierAgencyOrgKey,
        String awardingToptierAgencyCode,
        Long awardingToptierAgencyOrgKey,

        BigDecimal baseAndAllOptionsValue,
        BigDecimal baseExercisedOptionsVal,
        String cageCode,
        String category,
        String commercialItemAcquiDesc,
        String contractingOfficersDesc,
        String costOrPricingData,
        String costOrPricingDataDesc,
        String description,

        String dodClaimantProgCodDesc,
        String dodClaimantProgramCode,
        String extentCompeted,
        String fairOpportunityLimiDesc,
        Integer fiscalYear,

        Long fundingOfficeAgencyOrgKey,
        String fundingOfficeCode,
        String fundingSubtierAgencyCode,
        String fundingSubtierAgencyName,
        Long fundingSubtierAgencyOrgKey,
        String fundingToptierAgencyCode,
        Long fundingToptierAgencyOrgKey,

        String generatedUniqueAwardId,
        String idvType,
        String informationTechnologyCom,
        String laborStandardsDescrip,
        LocalDate lastModifiedDate,
        String multiYearContract,
        String multiYearContractDesc,
        String multipleOrSingleAwDesc,

        String naicsDescription,
        String nationalInterestAction,
        String nationalInterestDesc,
        Integer numberOfActions,
        Integer numberOfOffersReceived,
        LocalDate orderingPeriodEndDate,
        String otherThanFullAndOpenC,

        String parentRecipientUniqueId,
        String performanceBasedSeDesc,
        String placeOfPerformanceZip4a,
        String popCityName,
        String popCountyName,
        String popStateCode,

        BigDecimal potentialTotalValueAwar,
        String productOrServiceDescription,
        String programAcronym,
        String pulledFrom,
        String recipientHash,
        String recipientLocationCityName,
        String recipientLocationCongressionalCode,
        String recipientLocationCountyCode,
        String recipientLocationStateCode,
        String recipientLocationZipCode,
        String recipientUei,
        String recipientUniqueId,

        String recoveredMaterialsSDesc,
        String solicitationIdentifier,
        String solicitationProcedurDesc,
        String subcontractingPlanDesc,
        String typeDescription,
        String typeOfContractPricDesc,
        String typeOfContractPricing,
        String typeSetAside,
        String typeSetAsideDescription,
        String vendorDoingAsBusinessN,

        Double outlayedAmount,
        Double currentAwardValue,
        Double potentialAward,

        // Calculated remaining amount
        BigDecimal remainingAmount,

        List<SubAwardDto> subAwards,
List<FederalAccountDto> federalAccounts
) {

    public static AwardDto from(Award e) {

        List<SubAwardDto> subAwardDtos = e.getSubAwards() == null
                ? List.of()
                : e.getSubAwards().stream()
                    .map(SubAwardDto::from)
                    .toList();

        List<FederalAccountDto> federalAccountDtos =
        e.getFederalAccounts() == null
                ? List.of()
                : e.getFederalAccounts().stream()
                    .map(FederalAccountDto::from)
                    .toList();
        // Use stored subaward count.
        // Fall back to linked subaward records when null or 0.
        Integer storedCount = e.getSubawardCount();

        Integer subawardCount = storedCount != null && storedCount > 0
                ? storedCount
                : Integer.valueOf(subAwardDtos.size());

        // Calculate remaining amount
        BigDecimal remainingAmount = null;

        if (e.getTotalObligation() != null) {

            BigDecimal outlayed = e.getOutlayedAmount() != null
                    ? BigDecimal.valueOf(e.getOutlayedAmount())
                    : BigDecimal.ZERO;

            remainingAmount = e.getTotalObligation().subtract(outlayed);
        }

        return new AwardDto(
                e.getId(),
                e.getAwardId(),
                e.getContractNumber(),
                e.getContractId(),
                e.getVehicleKey(),
                e.getVehicleId(),
                e.getTotalObligation(),
                e.getParentRecipientId(),
                e.getParentRecipientName(),
                e.getRecipientId(),
                e.getRecipientName(),
                e.getAwardingAgencyId(),
                e.getAwardingAgencyName(),
                e.getFundingAgencyId(),
                e.getFundingAgencyName(),
                e.getAwardingOfficeName(),
                e.getFundingOfficeName(),
                e.getNaics(),
                e.getPsc(),
                subawardCount,
                e.getDateSigned(),
                e.getStartDate(),
                e.getEndDate(),
                e.getContractTitle(),

                // Additional API fields
                e.getActionDate(),
                e.getAwardType(),
                e.getAwardingOfficeAgencyOrgKey(),
                e.getAwardingOfficeCode(),
                e.getAwardingSubtierAgencyCode(),
                e.getAwardingSubtierAgencyName(),
                e.getAwardingSubtierAgencyOrgKey(),
                e.getAwardingToptierAgencyCode(),
                e.getAwardingToptierAgencyOrgKey(),

                e.getBaseAndAllOptionsValue(),
                e.getBaseExercisedOptionsVal(),
                e.getCageCode(),
                e.getCategory(),
                e.getCommercialItemAcquiDesc(),
                e.getContractingOfficersDesc(),
                e.getCostOrPricingData(),
                e.getCostOrPricingDataDesc(),
                e.getDescription(),

                e.getDodClaimantProgCodDesc(),
                e.getDodClaimantProgramCode(),
                e.getExtentCompeted(),
                e.getFairOpportunityLimiDesc(),
                e.getFiscalYear(),

                e.getFundingOfficeAgencyOrgKey(),
                e.getFundingOfficeCode(),
                e.getFundingSubtierAgencyCode(),
                e.getFundingSubtierAgencyName(),
                e.getFundingSubtierAgencyOrgKey(),
                e.getFundingToptierAgencyCode(),
                e.getFundingToptierAgencyOrgKey(),

                e.getGeneratedUniqueAwardId(),
                e.getIdvType(),
                e.getInformationTechnologyCom(),
                e.getLaborStandardsDescrip(),
                e.getLastModifiedDate(),
                e.getMultiYearContract(),
                e.getMultiYearContractDesc(),
                e.getMultipleOrSingleAwDesc(),

                e.getNaicsDescription(),
                e.getNationalInterestAction(),
                e.getNationalInterestDesc(),
                e.getNumberOfActions(),
                e.getNumberOfOffersReceived(),
                e.getOrderingPeriodEndDate(),
                e.getOtherThanFullAndOpenC(),

                e.getParentRecipientUniqueId(),
                e.getPerformanceBasedSeDesc(),
                e.getPlaceOfPerformanceZip4a(),
                e.getPopCityName(),
                e.getPopCountyName(),
                e.getPopStateCode(),

                e.getPotentialTotalValueAwar(),
                e.getProductOrServiceDescription(),
                e.getProgramAcronym(),
                e.getPulledFrom(),
                e.getRecipientHash(),
                e.getRecipientLocationCityName(),
                e.getRecipientLocationCongressionalCode(),
                e.getRecipientLocationCountyCode(),
                e.getRecipientLocationStateCode(),
                e.getRecipientLocationZipCode(),
                e.getRecipientUei(),
                e.getRecipientUniqueId(),

                e.getRecoveredMaterialsSDesc(),
                e.getSolicitationIdentifier(),
                e.getSolicitationProcedurDesc(),
                e.getSubcontractingPlanDesc(),
                e.getTypeDescription(),
                e.getTypeOfContractPricDesc(),
                e.getTypeOfContractPricing(),
                e.getTypeSetAside(),
                e.getTypeSetAsideDescription(),
                e.getVendorDoingAsBusinessN(),

                e.getOutlayedAmount(),
                e.getCurrentAwardValue(),
                e.getPotentialAward(),

                remainingAmount,

                subAwardDtos,
                federalAccountDtos
        );
    }
}
