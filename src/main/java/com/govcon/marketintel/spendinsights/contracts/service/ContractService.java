
package com.govcon.marketintel.spendinsights.contracts.service;

import com.govcon.marketintel.spendinsights.contracts.dto.ContractDto;
import com.govcon.marketintel.spendinsights.contracts.model.Contract;
import com.govcon.marketintel.spendinsights.contracts.repository.ContractRepository;

import org.springframework.transaction.annotation.Transactional;

import com.govcon.marketintel.shared.filtering.AccountScopedSearchService;
import com.govcon.marketintel.shared.filtering.FieldRegistry;
import com.govcon.marketintel.shared.account.CurrentAccount;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ContractService extends AccountScopedSearchService<Contract, ContractDto> {

    /** Allow-list for filtering AND sorting. Nothing outside this list can reach a query. */
    private static final FieldRegistry FIELDS = FieldRegistry.builder()

            // Existing fields
            .string("contractNumber")
            .string("contractTitle")
            .string("vehicleKey")
            .longValue("vehicleId")
            .decimal("totalObligation")
            .longValue("recipientId")
            .string("recipientName")
            .longValue("parentRecipientId")
            .string("parentRecipientName")
            .longValue("awardingAgencyId")
            .string("awardingAgencyName")
            .longValue("fundingAgencyId")
            .string("fundingAgencyName")
            .string("naics")
            .string("psc")
            .date("dateSigned")
            .date("startDate")
            .date("endDate")
            .string("solicitationNumber")
            .longValue("solicitationId")

            // Award identification
            .string("awardOrIdvFlag")
            .string("category")
            .string("contractKey")
            .string("apiAwardId")
            .string("generatedUniqueAwardId")
            .string("type")
            .string("typeDescription")
            .string("idvType")
            .string("idvTypeDescription")
            .string("typeOfIdc")
            .string("typeOfIdcDescription")

            // Awarding agency
            .string("awardingAgencyOfficeName")
            .string("awardingAgencySubtierCode")
            .longValue("awardingAgencySubtierOrgKey")
            .string("awardingAgencyToptierCode")
            .string("awardingSubAgencyName")
            .longValue("awardingToptierAgencyOrgKey")

            // Funding agency
            .string("fundingAgencyOfficeName")
            .string("fundingAgencySubtierCode")
            .longValue("fundingAgencySubtierOrgKey")
            .string("fundingAgencyToptierCode")
            .longValue("fundingAgencyToptierOrgKey")
            .string("fundingSubAgencyName")

            // Financial information
            .decimal("baseAndAllOptions")
            .decimal("baseExercisedOptions")
            .integer("numberOfActions")
            .integer("numberOfOffersReceived")
            .integer("subawardCount")

            // Recipient information
            .string("cageCode")
            .string("recipientUei")
            .string("recipientUniqueId")
            .string("recipientDoingBusinessAsName")
            .string("recipientParentUei")
            .string("parentRecipientUniqueId")

            // Dates
            .dateTime("lastModifiedDate")

            // Competition and pricing
            .string("costOrPricingData")
            .string("costOrPricingDataCode")
            .string("extentCompeted")
            .string("solicitationProcedures")
            .string("solicitationProcedureDescription")
            .string("typeOfContractPricing")
            .string("typeOfContractPricingCode")

            // Contract classifications
            .string("multiYearContract")
            .string("multiYearContractCode")
            .string("typeOfSetAside")
            .string("typeOfSetAsideCode")
            .string("dodAcquisitionProgramCode")
            .string("dodAcquisitionProgramDescription")
            .string("programAcronym")
            .string("itCommercialItemCategoryCode")

            // Geographic information
            .string("cityCode")
            .string("cityName")
            .string("congressionalCode")
            .string("countryCode")
            .string("countryName")
            .string("locationCountryCode")
            .string("stateCode")
            .string("stateName")

            // NAICS and product/service classification
            .string("naicsDescription")
            .string("productOrServiceCode")
            .string("productOrServiceCodeDescription")

            // Parent contract and solicitation information
            .string("parentAwardPiid")
            .string("solicitationIdentifier")

            // Description
            .string("description")

            .build();

    private static final List<String> KEYWORD_FIELDS = List.of(
            // Existing searchable fields
            "vehicleKey",
            "contractNumber",
            "recipientName",
            "parentRecipientName",
            "awardingAgencyName",
            "fundingAgencyName",
            "contractTitle",

            // Additional searchable fields
            "apiAwardId",
            "generatedUniqueAwardId",
            "contractKey",
            "awardOrIdvFlag",
            "category",
            "type",
            "typeDescription",
            "idvTypeDescription",
            "awardingAgencyOfficeName",
            "awardingSubAgencyName",
            "fundingAgencyOfficeName",
            "fundingSubAgencyName",
            "recipientUei",
            "recipientUniqueId",
            "recipientDoingBusinessAsName",
            "recipientParentUei",
            "cageCode",
            "naics",
            "naicsDescription",
            "psc",
            "productOrServiceCode",
            "productOrServiceCodeDescription",
            "description",
            "solicitationNumber",
            "solicitationIdentifier",
            "parentAwardPiid",
            "stateName",
            "cityName",
            "countryName"
    );

    public ContractService(
            ContractRepository repository,
            CurrentAccount currentAccount
    ) {
        super(
                repository,
                currentAccount,
                FIELDS,
                KEYWORD_FIELDS,
                Sort.by(Sort.Order.desc("totalObligation")),
                "Contract",
                ContractDto::from
        );
    }

      /** Detail lookup by the record's own unique key (contractNumber) rather than the database id. */
        @Transactional(readOnly = true)
        public ContractDto getByContractNumber(String contractNumber) {
        return getByKey("contractNumber", contractNumber);
        }
}
