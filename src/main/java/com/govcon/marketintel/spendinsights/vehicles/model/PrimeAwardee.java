package com.govcon.marketintel.spendinsights.vehicles.model;

import com.govcon.marketintel.shared.persistence.AccountScopedEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/** Table and columns are created automatically (ddl-auto=update). */
@Entity
@Table(name = "prime_awardee", indexes = @Index(name = "idx_prime_awardee_vehicle", columnList = "vehicle"))
@Getter
@Setter
public class PrimeAwardee extends AccountScopedEntity {

    /** Vehicle key (text), same idea as TaskOrder.vehicle. */
    @Column(name = "vehicle", length = 255)
    private String vehicle;

    /** Contract number. */
    @Column(name = "contract", length = 255)
    private String contract;

    @Column(name = "contract_title", length = 500)
    private String contractTitle;

    @Column(name = "total_obligation", precision = 20, scale = 2)
    private BigDecimal totalObligation;

    @Column(name = "recipient", length = 500)
    private String recipient;

    @Column(name = "parent_recipient", length = 500)
    private String parentRecipient;

    @Column(name = "awarding_agency", length = 500)
    private String awardingAgency;

    @Column(name = "funding_agency", length = 500)
    private String fundingAgency;

    @Column(name = "naics", length = 50)
    private String naics;

    @Column(name = "psc", length = 50)
    private String psc;

    @Column(name = "date_signed")
    private LocalDate dateSigned;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "solicitation", length = 255)
    private String solicitation;

    // Many Prime Awardees belong to one Vehicle (joined through prime_awardee.vehicle_id)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicleEntity;
}
