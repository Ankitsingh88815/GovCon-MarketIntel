package com.govcon.marketintel.spendinsights.awards.model;

import com.govcon.marketintel.shared.persistence.AccountScopedEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
    name = "sub_awards",
    indexes = {
        @Index(name = "idx_sub_awards_award_id", columnList = "award_id"),
        @Index(name = "idx_sub_awards_uei", columnList = "uei")
    }
)
@Getter
@Setter
public class SubAward extends AccountScopedEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "award_id", nullable = false)
    private Award award;

    @Column(name = "name", length = 500)
    private String name;

    @Column(name = "uei", length = 50)
    private String uei;

    @Column(name = "amount", precision = 20, scale = 2)
    private BigDecimal amount;

    @Column(name = "action_date")
    private LocalDateTime actionDate;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
}
