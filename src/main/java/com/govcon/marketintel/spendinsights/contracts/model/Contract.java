
package com.govcon.marketintel.spendinsights.contracts.model;

import com.govcon.marketintel.shared.persistence.AccountScopedEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

@Entity
@Table(
    name = "contract",
    indexes = @Index(
        name = "idx_contracts_number",
        columnList = "contract_number"
    )
)
@Getter
public class Contract extends AccountScopedEntity {

    // Existing fields - retained without changes

    @Column(name = "contract_number")
    private String contractNumber;

    @Column(name = "contract_title")
    private String contractTitle;

    @Column(name = "vehicle_key")
    private String vehicleKey;

    @Column(name = "vehicle_id")
    private Long vehicleId;

    @Column(name = "total_obligation", precision = 19, scale = 2)
    private BigDecimal totalObligation;

    @Column(name = "recipient_id")
    private Long recipientId;

    @Column(name = "recipient_name")
    private String recipientName;

    @Column(name = "parent_recipient_id")
    private Long parentRecipientId;

    @Column(name = "parent_recipient_name")
    private String parentRecipientName;

    @Column(name = "awarding_agency_id")
    private Long awardingAgencyId;

    @Column(name = "awarding_agency_name")
    private String awardingAgencyName;

    @Column(name = "funding_agency_id")
    private Long fundingAgencyId;

    @Column(name = "funding_agency_name")
    private String fundingAgencyName;

    @Column(name = "naics")
    private String naics;

    @Column(name = "psc")
    private String psc;

    @Column(name = "date_signed")
    private LocalDate dateSigned;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "solicitation_number")
    private String solicitationNumber;

    @Column(name = "solicitation_id")
    private Long solicitationId;


    // Additional API fields

    // Award identification

    @Column(name = "award_or_idv_flag", length = 50)
    private String awardOrIdvFlag;

    @Column(name = "category", length = 100)
    private String category;

    @Column(name = "contract_key", length = 255)
    private String contractKey;

    @Column(name = "api_award_id", length = 100)
    private String apiAwardId;

    @Column(name = "generated_unique_award_id", length = 255)
    private String generatedUniqueAwardId;

    @Column(name = "type", length = 100)
    private String type;

    @Column(name = "type_description", columnDefinition = "TEXT")
    private String typeDescription;

    @Column(name = "idv_type", length = 100)
    private String idvType;

    @Column(name = "idv_type_description", columnDefinition = "TEXT")
    private String idvTypeDescription;

    @Column(name = "type_of_idc", length = 100)
    private String typeOfIdc;

    @Column(name = "type_of_idc_description", columnDefinition = "TEXT")
    private String typeOfIdcDescription;


    // Awarding agency

    @Column(name = "awarding_agency_office_name", length = 500)
    private String awardingAgencyOfficeName;

    @Column(name = "awarding_agency_subtier_code", length = 100)
    private String awardingAgencySubtierCode;

    @Column(name = "awarding_agency_subtier_org_key")
    private Long awardingAgencySubtierOrgKey;

    @Column(name = "awarding_agency_toptier_code", length = 100)
    private String awardingAgencyToptierCode;

    @Column(name = "awarding_sub_agency_name", length = 500)
    private String awardingSubAgencyName;

    @Column(name = "awarding_toptier_agency_org_key")
    private Long awardingToptierAgencyOrgKey;


    // Funding agency

    @Column(name = "funding_agency_office_name", length = 500)
    private String fundingAgencyOfficeName;

    @Column(name = "funding_agency_subtier_code", length = 100)
    private String fundingAgencySubtierCode;

    @Column(name = "funding_agency_subtier_org_key")
    private Long fundingAgencySubtierOrgKey;

    @Column(name = "funding_agency_toptier_code", length = 100)
    private String fundingAgencyToptierCode;

    @Column(name = "funding_agency_toptier_org_key")
    private Long fundingAgencyToptierOrgKey;

    @Column(name = "funding_sub_agency_name", length = 500)
    private String fundingSubAgencyName;


    // Contract financial information

    @Column(name = "base_and_all_options", precision = 20, scale = 2)
    private BigDecimal baseAndAllOptions;

    @Column(name = "base_exercised_options", precision = 20, scale = 2)
    private BigDecimal baseExercisedOptions;

    @Column(name = "number_of_actions")
    private Integer numberOfActions;

    @Column(name = "number_of_offers_received")
    private Integer numberOfOffersReceived;

    @Column(name = "subaward_count")
    private Integer subawardCount;


    // Recipient information

    @Column(name = "cage_code", length = 50)
    private String cageCode;

    @Column(name = "recipient_uei", length = 100)
    private String recipientUei;

    @Column(name = "recipient_unique_id", length = 100)
    private String recipientUniqueId;

    @Column(name = "recipient_doing_business_as_name", length = 500)
    private String recipientDoingBusinessAsName;

    @Column(name = "recipient_parent_uei", length = 100)
    private String recipientParentUei;

    @Column(name = "parent_recipient_unique_id", length = 100)
    private String parentRecipientUniqueId;


    // Contract dates

    @Column(name = "last_modified_date")
    private LocalDateTime lastModifiedDate;


    // Competition and pricing information

    @Column(name = "cost_or_pricing_data", length = 100)
    private String costOrPricingData;

    @Column(name = "cost_or_pricing_data_code", length = 50)
    private String costOrPricingDataCode;

    @Column(name = "extent_competed", length = 100)
    private String extentCompeted;

    @Column(name = "solicitation_procedures", length = 100)
    private String solicitationProcedures;

    @Column(name = "solicitation_procedure_description", columnDefinition = "TEXT")
    private String solicitationProcedureDescription;

    @Column(name = "type_of_contract_pricing", length = 255)
    private String typeOfContractPricing;

    @Column(name = "type_of_contract_pricing_code", length = 50)
    private String typeOfContractPricingCode;


    // Contract options and classifications

    @Column(name = "multi_year_contract", length = 50)
    private String multiYearContract;

    @Column(name = "multi_year_contract_code", length = 50)
    private String multiYearContractCode;

    @Column(name = "type_of_set_aside", columnDefinition = "TEXT")
    private String typeOfSetAside;

    @Column(name = "type_of_set_aside_code", length = 100)
    private String typeOfSetAsideCode;

    @Column(name = "dod_acquisition_program_code", length = 100)
    private String dodAcquisitionProgramCode;

    @Column(name = "dod_acquisition_program_description", columnDefinition = "TEXT")
    private String dodAcquisitionProgramDescription;

    @Column(name = "program_acronym", length = 255)
    private String programAcronym;

    @Column(name = "it_commercial_item_category_code", length = 100)
    private String itCommercialItemCategoryCode;


    // Geographic information

    @Column(name = "city_code", length = 100)
    private String cityCode;

    @Column(name = "city_name", length = 255)
    private String cityName;

    @Column(name = "congressional_code", length = 50)
    private String congressionalCode;

    @Column(name = "country_code", length = 100)
    private String countryCode;

    @Column(name = "country_name", length = 255)
    private String countryName;

    @Column(name = "location_country_code", length = 100)
    private String locationCountryCode;

    @Column(name = "state_code", length = 100)
    private String stateCode;

    @Column(name = "state_name", length = 255)
    private String stateName;


    // NAICS and product/service classification

    @Column(name = "naics_description", columnDefinition = "TEXT")
    private String naicsDescription;

    @Column(name = "product_or_service_code", length = 100)
    private String productOrServiceCode;

    @Column(name = "product_or_service_code_description", columnDefinition = "TEXT")
    private String productOrServiceCodeDescription;


    // Parent contract information

    @Column(name = "parent_award_piid", length = 255)
    private String parentAwardPiid;

    @Column(name = "solicitation_identifier", length = 255)
    private String solicitationIdentifier;


    // Additional contract description

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

        /**
     * One Contract can contain multiple Task Orders.
     * The relationship is owned by TaskOrder.contract
     * through task_order.contract_id.
     */
    @OneToMany(
        mappedBy = "contract",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<TaskOrder> taskOrders = new ArrayList<>();

    public void addTaskOrder(TaskOrder taskOrder) {
        taskOrders.add(taskOrder);
        taskOrder.setContract(this);
    }

    public void removeTaskOrder(TaskOrder taskOrder) {
        taskOrders.remove(taskOrder);
        taskOrder.setContract(null);
    }

    @Column(name = "competitor", length = 500)
    private String competitor;
}
