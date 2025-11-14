package com.credit_card.transaction.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.credit_card.transaction.entity.CreditCard;

@Repository
public interface CreditCardRepository extends JpaRepository<CreditCard, Integer> {

    Optional<CreditCard> findByCreditCardNumber(String creditCardNumber);
}
