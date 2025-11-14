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
@Table(name = "credit_card")
public class CreditCard {

    @Id
    @Min(1)
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "CREDIT_CARD_SEQUENCE", sequenceName = "CREDIT_CARD_SEQUENCE")
    private int creditCardIdCode;
    @Column(name = "card_number")
    private String creditCardNumber;
    @Column(name = "expiration")
    private String creditCardExpiration;
    @Column(name = "cvv")
    private String creditCardCvv;
    @Column(name = "status")
    private Boolean creditCardStatus;
    @ManyToOne
    @JoinColumn(name = "client_id", referencedColumnName = "id")
    private Client creditCardClient;
}
