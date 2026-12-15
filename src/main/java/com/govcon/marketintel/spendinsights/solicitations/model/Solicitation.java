
package com.govcon.marketintel.spendinsights.solicitations.model;

import com.govcon.marketintel.shared.persistence.AccountScopedEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;

@Entity
@Table(
    name = "solicitation",
    indexes = @Index(
        name = "idx_solicitations_number",
        columnList = "solicitation_number"
    )
)
@Getter
public class Solicitation extends AccountScopedEntity {

    // Existing fields - retained without changes

    @Column(name = "solicitation_number")
    private String solicitationNumber;

    @Column(name = "title")
    private String title;

    @Column(name = "top_office_id")
    private Long topOfficeId;

    @Column(name = "top_office_name")
    private String topOfficeName;

    @Column(name = "posted_date")
    private LocalDate postedDate;

    @Column(name = "set_aside")
    private String setAside;

    @Column(name = "solicitation_type")
    private String solicitationType;

    @Column(name = "response_due_date")
    private LocalDateTime responseDueDate;

    @Column(name = "naics")
    private String naics;

    @Column(name = "psc")
    private String psc;

    @Column(name = "department")
    private String department;


    // Additional API fields

    @Column(name = "notice_id", length = 255)
    private String noticeId;

    @Column(name = "sub_tier", length = 500)
    private String subTier;

    @Column(name = "fpds_code", length = 100)
    private String fpdsCode;

    @Column(name = "office", length = 500)
    private String office;

    @Column(name = "type", length = 100)
    private String type;

    @Column(name = "base_type", length = 100)
    private String baseType;

    @Column(name = "archive_type", length = 100)
    private String archiveType;

    @Column(name = "archive_date")
    private LocalDate archiveDate;

    @Column(name = "set_aside_code", length = 100)
    private String setAsideCode;

    @Column(name = "response_deadline")
    private LocalDate responseDeadline;

    @Column(name = "naics_code", length = 50)
    private String naicsCode;

    @Column(name = "classification_code", length = 50)
    private String classificationCode;

    @Column(name = "pop_street_address", columnDefinition = "TEXT")
    private String popStreetAddress;

    @Column(name = "pop_city", length = 255)
    private String popCity;

    @Column(name = "pop_state", length = 100)
    private String popState;

    @Column(name = "pop_zip", length = 50)
    private String popZip;

    @Column(name = "pop_country", length = 100)
    private String popCountry;

    @Column(name = "active", length = 20)
    private String active;

    @Column(name = "award_number", length = 255)
    private String awardNumber;

    @Column(name = "award_date")
    private LocalDate awardDate;

    @Column(name = "award_amount", precision = 20, scale = 2)
    private BigDecimal awardAmount;

    @Column(name = "awardee", length = 500)
    private String awardee;

    @Column(name = "primary_contact_title", length = 255)
    private String primaryContactTitle;

    @Column(name = "primary_contact_full_name", length = 500)
    private String primaryContactFullName;

    @Column(name = "primary_contact_email", length = 255)
    private String primaryContactEmail;

    @Column(name = "primary_contact_phone", length = 100)
    private String primaryContactPhone;

    @Column(name = "primary_contact_fax", length = 100)
    private String primaryContactFax;

    @Column(name = "secondary_contact_title", length = 255)
    private String secondaryContactTitle;

    @Column(name = "secondary_contact_full_name", length = 500)
    private String secondaryContactFullName;

    @Column(name = "secondary_contact_email", length = 255)
    private String secondaryContactEmail;

    @Column(name = "secondary_contact_phone", length = 100)
    private String secondaryContactPhone;

    @Column(name = "secondary_contact_fax", length = 100)
    private String secondaryContactFax;

    @Column(name = "organization_type", length = 100)
    private String organizationType;

    @Column(name = "state", length = 100)
    private String state;

    @Column(name = "city", length = 255)
    private String city;

    @Column(name = "zip_code", length = 50)
    private String zipCode;

    @Column(name = "country_code", length = 50)
    private String countryCode;

    @Column(name = "additional_info_link", columnDefinition = "TEXT")
    private String additionalInfoLink;

    @Column(name = "link", columnDefinition = "TEXT")
    private String link;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "department_org_key")
    private Long departmentOrgKey;

    @Column(name = "subtier_org_key")
    private Long subtierOrgKey;

    @Column(name = "office_org_key")
    private Long officeOrgKey;

    @Column(name = "is_latest")
    private Boolean isLatest;

    @Column(name = "naics_description", columnDefinition = "TEXT")
    private String naicsDescription;

    @Column(name = "psc_description", columnDefinition = "TEXT")
    private String pscDescription;
}
