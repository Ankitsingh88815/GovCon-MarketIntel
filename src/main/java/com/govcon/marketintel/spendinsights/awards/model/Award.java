
package com.govcon.marketintel.spendinsights.awards.model;

import com.govcon.marketintel.shared.persistence.AccountScopedEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

@Entity
@Table(
    name = "award",
    indexes = {
        @Index(name = "idx_award_award_id", columnList = "award_id")
    },
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_award_award_id",
            columnNames = "award_id"
        )
    }
)
@Getter
public class Award extends AccountScopedEntity {

    @Column(name = "award_id", nullable = false, unique = true)
    private String awardId;

    @Column(name = "contract_number")
    private String contractNumber;

    @Column(name = "contract_id")
    private Long contractId;

    @Column(name = "vehicle_key")
    private String vehicleKey;

    @Column(name = "vehicle_id")
    private Long vehicleId;

    @Column(name = "total_obligation", precision = 20, scale = 2)
    private BigDecimal totalObligation;

    @Column(name = "parent_recipient_id")
    private Long parentRecipientId;

    @Column(name = "parent_recipient_name", length = 500)
    private String parentRecipientName;

    @Column(name = "recipient_id")
    private Long recipientId;

    @Column(name = "recipient_name", length = 500)
    private String recipientName;

    @Column(name = "awarding_agency_id")
    private Long awardingAgencyId;

    @Column(name = "awarding_agency_name", length = 500)
    private String awardingAgencyName;

    @Column(name = "funding_agency_id")
    private Long fundingAgencyId;

    @Column(name = "funding_agency_name", length = 500)
    private String fundingAgencyName;

    @Column(name = "awarding_office_name", length = 500)
    private String awardingOfficeName;

    @Column(name = "funding_office_name", length = 500)
    private String fundingOfficeName;

    @Column(name = "naics", length = 50)
    private String naics;

    @Column(name = "psc", length = 50)
    private String psc;

    @Column(name = "subaward_count")
    private Integer subawardCount;

    @Column(name = "date_signed")
    private LocalDate dateSigned;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "contract_title", columnDefinition = "TEXT")
    private String contractTitle;

    // Additional API fields

    @Column(name = "action_date")
    private LocalDate actionDate;

    @Column(name = "award_type", length = 50)
    private String awardType;

    @Column(name = "awarding_office_agency_org_key")
    private Long awardingOfficeAgencyOrgKey;

    @Column(name = "awarding_office_code", length = 50)
    private String awardingOfficeCode;

    @Column(name = "awarding_subtier_agency_code", length = 50)
    private String awardingSubtierAgencyCode;

    @Column(name = "awarding_subtier_agency_name", length = 500)
    private String awardingSubtierAgencyName;

    @Column(name = "awarding_subtier_agency_org_key")
    private Long awardingSubtierAgencyOrgKey;

    @Column(name = "awarding_toptier_agency_code", length = 50)
    private String awardingToptierAgencyCode;

    @Column(name = "awarding_toptier_agency_org_key")
    private Long awardingToptierAgencyOrgKey;

    @Column(name = "base_and_all_options_value", precision = 20, scale = 2)
    private BigDecimal baseAndAllOptionsValue;

    @Column(name = "base_exercised_options_val", precision = 20, scale = 2)
    private BigDecimal baseExercisedOptionsVal;

    @Column(name = "cage_code", length = 50)
    private String cageCode;

    @Column(name = "category", length = 100)
    private String category;

    @Column(name = "commercial_item_acqui_desc", columnDefinition = "TEXT")
    private String commercialItemAcquiDesc;

    @Column(name = "contracting_officers_desc", columnDefinition = "TEXT")
    private String contractingOfficersDesc;

    @Column(name = "cost_or_pricing_data", length = 20)
    private String costOrPricingData;

    @Column(name = "cost_or_pricing_data_desc", length = 100)
    private String costOrPricingDataDesc;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "dod_claimant_prog_cod_desc", length = 255)
    private String dodClaimantProgCodDesc;

    @Column(name = "dod_claimant_program_code", length = 50)
    private String dodClaimantProgramCode;

    @Column(name = "extent_competed", length = 50)
    private String extentCompeted;

    @Column(name = "fair_opportunity_limi_desc", columnDefinition = "TEXT")
    private String fairOpportunityLimiDesc;

    @Column(name = "fiscal_year")
    private Integer fiscalYear;

    @Column(name = "funding_office_agency_org_key")
    private Long fundingOfficeAgencyOrgKey;

    @Column(name = "funding_office_code", length = 50)
    private String fundingOfficeCode;

    @Column(name = "funding_subtier_agency_code", length = 50)
    private String fundingSubtierAgencyCode;

    @Column(name = "funding_subtier_agency_name", length = 500)
    private String fundingSubtierAgencyName;

    @Column(name = "funding_subtier_agency_org_key")
    private Long fundingSubtierAgencyOrgKey;

    @Column(name = "funding_toptier_agency_code", length = 50)
    private String fundingToptierAgencyCode;

    @Column(name = "funding_toptier_agency_org_key")
    private Long fundingToptierAgencyOrgKey;

    @Column(name = "generated_unique_award_id", length = 500)
    private String generatedUniqueAwardId;

    @Column(name = "idv_type", length = 100)
    private String idvType;

    @Column(name = "information_technology_com", length = 50)
    private String informationTechnologyCom;

    @Column(name = "labor_standards_descrip", length = 100)
    private String laborStandardsDescrip;

    @Column(name = "last_modified_date")
    private LocalDate lastModifiedDate;

    @Column(name = "multi_year_contract", length = 20)
    private String multiYearContract;

    @Column(name = "multi_year_contract_desc", length = 100)
    private String multiYearContractDesc;

    @Column(name = "multiple_or_single_aw_desc", columnDefinition = "TEXT")
    private String multipleOrSingleAwDesc;

    @Column(name = "naics_description", columnDefinition = "TEXT")
    private String naicsDescription;

    @Column(name = "national_interest_action", length = 100)
    private String nationalInterestAction;

    @Column(name = "national_interest_desc", columnDefinition = "TEXT")
    private String nationalInterestDesc;

    @Column(name = "number_of_actions")
    private Integer numberOfActions;

    @Column(name = "number_of_offers_received")
    private Integer numberOfOffersReceived;

    @Column(name = "ordering_period_end_date")
    private LocalDate orderingPeriodEndDate;

    @Column(name = "other_than_full_and_open_c", columnDefinition = "TEXT")
    private String otherThanFullAndOpenC;

    @Column(name = "parent_recipient_unique_id", length = 100)
    private String parentRecipientUniqueId;

    @Column(name = "performance_based_se_desc", columnDefinition = "TEXT")
    private String performanceBasedSeDesc;

    @Column(name = "place_of_performance_zip4a", length = 50)
    private String placeOfPerformanceZip4a;

    @Column(name = "pop_city_name", length = 255)
    private String popCityName;

    @Column(name = "pop_county_name", length = 255)
    private String popCountyName;

    @Column(name = "pop_state_code", length = 20)
    private String popStateCode;

    @Column(name = "potential_total_value_awar", precision = 20, scale = 2)
    private BigDecimal potentialTotalValueAwar;

    @Column(name = "product_or_service_description", columnDefinition = "TEXT")
    private String productOrServiceDescription;

    @Column(name = "program_acronym", length = 100)
    private String programAcronym;

    @Column(name = "pulled_from", length = 100)
    private String pulledFrom;

    @Column(name = "recipient_hash", length = 100)
    private String recipientHash;

    @Column(name = "recipient_location_city_name", length = 255)
    private String recipientLocationCityName;

    @Column(name = "recipient_location_congressional_code", length = 50)
    private String recipientLocationCongressionalCode;

    @Column(name = "recipient_location_county_code", length = 50)
    private String recipientLocationCountyCode;

    @Column(name = "recipient_location_state_code", length = 20)
    private String recipientLocationStateCode;

    @Column(name = "recipient_location_zip_code", length = 50)
    private String recipientLocationZipCode;

    @Column(name = "recipient_uei", length = 50)
    private String recipientUei;

    @Column(name = "recipient_unique_id", length = 100)
    private String recipientUniqueId;

    @Column(name = "recovered_materials_s_desc", columnDefinition = "TEXT")
    private String recoveredMaterialsSDesc;

    @Column(name = "solicitation_identifier", length = 255)
    private String solicitationIdentifier;

    @Column(name = "solicitation_procedur_desc", columnDefinition = "TEXT")
    private String solicitationProcedurDesc;

    @Column(name = "subcontracting_plan_desc", columnDefinition = "TEXT")
    private String subcontractingPlanDesc;

    @Column(name = "type_description", length = 255)
    private String typeDescription;

    @Column(name = "type_of_contract_pric_desc", columnDefinition = "TEXT")
    private String typeOfContractPricDesc;

    @Column(name = "type_of_contract_pricing", length = 50)
    private String typeOfContractPricing;

    @Column(name = "type_set_aside", length = 100)
    private String typeSetAside;

    @Column(name = "type_set_aside_description", columnDefinition = "TEXT")
    private String typeSetAsideDescription;

    @Column(name = "vendor_doing_as_business_n", columnDefinition = "TEXT")
    private String vendorDoingAsBusinessN;


    /**
     * One Award can contain multiple SubAward records.
     * The relationship is owned by SubAward.award through sub_awards.award_id.
     */
    @OneToMany(
        mappedBy = "award",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<SubAward> subAwards = new ArrayList<>();

    public void addSubAward(SubAward subAward) {
        subAwards.add(subAward);
        subAward.setAward(this);
    }

    public void removeSubAward(SubAward subAward) {
        subAwards.remove(subAward);
        subAward.setAward(null);
    }

    @Column(name = "outlayed_amount")
    private Double  outlayedAmount;

    @Column(name = "current_award_value")
    private Double  currentAwardValue;

    @Column(name = "potential_award")
    private Double  potentialAward;

    @OneToMany(
    mappedBy = "award",
    cascade = CascadeType.ALL,
    orphanRemoval = true
)
private List<FederalAccount> federalAccounts = new ArrayList<>();

public void addFederalAccount(FederalAccount federalAccount) {
    federalAccounts.add(federalAccount);
    federalAccount.setAward(this);
}

public void removeFederalAccount(FederalAccount federalAccount) {
    federalAccounts.remove(federalAccount);
    federalAccount.setAward(null);
}
}
