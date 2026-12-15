
package com.govcon.marketintel.spendinsights.awards.service;

import com.govcon.marketintel.spendinsights.awards.dto.AwardDto;
import com.govcon.marketintel.spendinsights.awards.model.Award;
import com.govcon.marketintel.spendinsights.awards.repository.AwardRepository;
import com.govcon.marketintel.shared.account.CurrentAccount;
import com.govcon.marketintel.shared.filtering.AccountScopedSearchService;
import com.govcon.marketintel.shared.filtering.FieldRegistry;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AwardService extends AccountScopedSearchService<Award, AwardDto> {

    /**
     * Allow-list for filtering AND sorting.
     * Only registered entity properties can reach a query.
     */
    private static final FieldRegistry FIELDS = FieldRegistry.builder()

            // Original award fields
            .string("awardId")
            .string("contractNumber")
            .longValue("contractId")
            .string("vehicleKey")
            .longValue("vehicleId")
            .decimal("totalObligation")
            .longValue("parentRecipientId")
            .string("parentRecipientName")
            .longValue("recipientId")
            .string("recipientName")
            .longValue("awardingAgencyId")
            .string("awardingAgencyName")
            .longValue("fundingAgencyId")
            .string("fundingAgencyName")
            .string("awardingOfficeName")
            .string("fundingOfficeName")
            .string("naics")
            .string("psc")
            .integer("subawardCount")
            .date("dateSigned")
            .date("startDate")
            .date("endDate")
            .string("contractTitle")

            // Additional API fields
            .date("actionDate")
            .string("awardType")
            .longValue("awardingOfficeAgencyOrgKey")
            .string("awardingOfficeCode")
            .string("awardingSubtierAgencyCode")
            .string("awardingSubtierAgencyName")
            .longValue("awardingSubtierAgencyOrgKey")
            .string("awardingToptierAgencyCode")
            .longValue("awardingToptierAgencyOrgKey")

            .decimal("baseAndAllOptionsValue")
            .decimal("baseExercisedOptionsVal")

            .string("cageCode")
            .string("category")
            .string("commercialItemAcquiDesc")
            .string("contractingOfficersDesc")
            .string("costOrPricingData")
            .string("costOrPricingDataDesc")
            .string("description")

            .string("dodClaimantProgCodDesc")
            .string("dodClaimantProgramCode")
            .string("extentCompeted")
            .string("fairOpportunityLimiDesc")
            .integer("fiscalYear")

            .longValue("fundingOfficeAgencyOrgKey")
            .string("fundingOfficeCode")
            .string("fundingSubtierAgencyCode")
            .string("fundingSubtierAgencyName")
            .longValue("fundingSubtierAgencyOrgKey")
            .string("fundingToptierAgencyCode")
            .longValue("fundingToptierAgencyOrgKey")

            .string("generatedUniqueAwardId")
            .string("idvType")
            .string("informationTechnologyCom")
            .string("laborStandardsDescrip")
            .date("lastModifiedDate")
            .string("multiYearContract")
            .string("multiYearContractDesc")
            .string("multipleOrSingleAwDesc")

            .string("naicsDescription")
            .string("nationalInterestAction")
            .string("nationalInterestDesc")
            .integer("numberOfActions")
            .integer("numberOfOffersReceived")
            .date("orderingPeriodEndDate")
            .string("otherThanFullAndOpenC")

            .string("parentRecipientUniqueId")
            .string("performanceBasedSeDesc")
            .string("placeOfPerformanceZip4a")
            .string("popCityName")
            .string("popCountyName")
            .string("popStateCode")

            .decimal("potentialTotalValueAwar")
            .string("productOrServiceDescription")
            .string("programAcronym")
            .string("pulledFrom")
            .string("recipientHash")
            .string("recipientLocationCityName")
            .string("recipientLocationCongressionalCode")
            .string("recipientLocationCountyCode")
            .string("recipientLocationStateCode")
            .string("recipientLocationZipCode")
            .string("recipientUei")
            .string("recipientUniqueId")

            .string("recoveredMaterialsSDesc")
            .string("solicitationIdentifier")
            .string("solicitationProcedurDesc")
            .string("subcontractingPlanDesc")
            .string("typeDescription")
            .string("typeOfContractPricDesc")
            .string("typeOfContractPricing")
            .string("typeSetAside")
            .string("typeSetAsideDescription")
            .string("vendorDoingAsBusinessN")

            .build();

    /**
     * Fields searched when a user provides a general keyword.
     */
    private static final List<String> KEYWORD_FIELDS = List.of(
            "vehicleKey",
            "contractNumber",
            "awardId",
            "awardingOfficeName",
            "fundingOfficeName",
            "recipientName",
            "parentRecipientName",
            "awardingAgencyName",
            "fundingAgencyName",
            "contractTitle",
            "description",
            "recipientUei",
            "recipientUniqueId",
            "generatedUniqueAwardId",
            "naics",
            "naicsDescription",
            "psc",
            "cageCode",
            "solicitationIdentifier",
            "category",
            "awardType",
            "programAcronym",
            "popCityName",
            "popCountyName",
            "popStateCode",
            "recipientLocationCityName",
            "recipientLocationStateCode",
            "recipientLocationZipCode",
            "productOrServiceDescription"
    );

    public AwardService(
            AwardRepository repository,
            CurrentAccount currentAccount
    ) {
        super(
                repository,
                currentAccount,
                FIELDS,
                KEYWORD_FIELDS,
                Sort.by(Sort.Order.desc("totalObligation")),
                "Award",
                AwardDto::from
        );
    }

    /**
     * Detail lookup using the unique award ID
     * instead of the database primary key.
     */
    public AwardDto getByAwardId(String awardId) {
        return getByKey("awardId", awardId);
    }
}
