package com.credit_card.transaction.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "credit_line")
public class CreditLine {

    @Id
    @Min(1)
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "CREDIT_LINE_SEQUENCE", sequenceName = "CREDIT_LINE_SEQUENCE")
    private int creditLineIdCode;
    @Column(name = "credit_line")
    private double creditLineAmount;
    @Column(name = "available_amount")
    private double creditLineAvailableAmount;
    @Column(name = "bylling_cycle")
    private String creditLineByllingCycle;
    @Column(name = "bylling_date")
    private String creditLineByllingDate;
    @Column(name = "currency")
    private String creditLineCurrency;
    @ManyToOne
    @JoinColumn(name = "credit_card_id", referencedColumnName = "id")
    private CreditCard creditLineCreditCard;
}
