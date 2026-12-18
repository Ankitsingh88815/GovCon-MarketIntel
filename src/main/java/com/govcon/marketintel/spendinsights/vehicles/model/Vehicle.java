package com.govcon.marketintel.spendinsights.vehicles.model;

import com.govcon.marketintel.shared.persistence.AccountScopedEntity;
import com.govcon.marketintel.spendinsights.contracts.model.TaskOrder;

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

/** Table and columns are created automatically (ddl-auto=update). Rename via @Table/@Column if needed. */
@Entity
@Table(name = "vehicles", indexes = @Index(name = "idx_vehicles_contract_key", columnList = "contract_key"))
@Getter
public class Vehicle extends AccountScopedEntity {

    @Column(name = "contract_key")
    private String contractKey;

    @Column(name = "contract_title")
    private String contractTitle;

    @Column(name = "total_obligation", precision = 19, scale = 2)
    private BigDecimal totalObligation;

    @Column(name = "awarding_agency_id")
    private Long awardingAgencyId;

    @Column(name = "awarding_agency_name")
    private String awardingAgencyName;

    @Column(name = "funding_agency_id")
    private Long fundingAgencyId;

    @Column(name = "funding_agency_name")
    private String fundingAgencyName;

    @Column(name = "ceiling_amount", precision = 19, scale = 2)
    private BigDecimal ceilingAmount;

    @Column(name = "total_contracts")
    private Integer totalContracts;

    @Column(name = "total_awards")
    private Integer totalAwards;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "naics", length = 50)
    private String naics;

    @Column(name = "psc", length = 50)
    private String psc;

    @Column(name = "set_aside", length = 255)
    private String setAside;


    /**
     * One Vehicle can contain multiple Task Orders.
     * The relationship is owned by TaskOrder.vehicleEntity
     * through task_order.vehicle_id.
     */
    @OneToMany(
        mappedBy = "vehicleEntity",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<TaskOrder> taskOrders = new ArrayList<>();

    /**
     * One Vehicle can have multiple Prime Awardees.
     * The relationship is owned by PrimeAwardee.vehicleEntity
     * through prime_awardee.vehicle_id.
     */
    @OneToMany(
        mappedBy = "vehicleEntity",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<PrimeAwardee> primeAwardees = new ArrayList<>();

    public void addPrimeAwardee(PrimeAwardee primeAwardee) {
        primeAwardees.add(primeAwardee);
        primeAwardee.setVehicleEntity(this);
    }

    public void removePrimeAwardee(PrimeAwardee primeAwardee) {
        primeAwardees.remove(primeAwardee);
        primeAwardee.setVehicleEntity(null);
    }

    public void addTaskOrder(TaskOrder taskOrder) {
        taskOrders.add(taskOrder);
        taskOrder.setVehicleEntity(this);
    }

    public void removeTaskOrder(TaskOrder taskOrder) {
        taskOrders.remove(taskOrder);
        taskOrder.setVehicleEntity(null);
    }
}