package com.govcon.marketintel.spendinsights.awards.model;

import com.govcon.marketintel.shared.persistence.AccountScopedEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "federal_account")
@Getter
@Setter
public class FederalAccount extends AccountScopedEntity {

    @Column(name = "federal_account", length = 500)
    private String federalAccount;

    @Column(name = "obligated_amount", precision = 20, scale = 2)
    private BigDecimal obligatedAmount;

    @Column(name = "percentage_of_total", precision = 10, scale = 4)
    private BigDecimal percentageOfTotal;

    @Column(name = "funding_agency", length = 500)
    private String fundingAgency;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "award_id")
    private Award award;
}
