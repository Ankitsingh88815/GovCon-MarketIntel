package com.govcon.marketintel.spendinsights.contracts.model;

import com.govcon.marketintel.shared.persistence.AccountScopedEntity;
import com.govcon.marketintel.spendinsights.vehicles.model.Vehicle;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "task_order")
@Getter
@Setter
public class TaskOrder extends AccountScopedEntity {

    @Column(name = "vehicle", length = 255)
    private String vehicle;

    @Column(name = "contract_number", length = 255)
    private String contractNumber;

    @Column(name = "award_id", length = 255)
    private String awardId;

    @Column(name = "total_obligation", precision = 20, scale = 2)
    private BigDecimal totalObligation;

    @Column(name = "parent_recipient_name", length = 500)
    private String parentRecipientName;

    @Column(name = "recipient", length = 500)
    private String recipient;

    @Column(name = "awarding_agency", length = 500)
    private String awardingAgency;

    @Column(name = "funding_agency", length = 500)
    private String fundingAgency;

    @Column(name = "naics", length = 50)
    private String naics;

    @Column(name = "psc", length = 50)
    private String psc;

    @Column(name = "subaward")
    private Integer subaward;

    @Column(name = "date_signed")
    private LocalDate dateSigned;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    // Many Task Orders belong to one Contract
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id")
    private Contract contract;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicleEntity;
}
