package com.credit_card.transaction.repository;

import com.credit_card.transaction.entity.CreditCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.credit_card.transaction.entity.CreditLine;

import java.util.List;
import java.util.Optional;

@Repository
public interface CreditLineRepository extends JpaRepository<CreditLine, Integer> {

    @Query(value = "SELECT * FROM credit_line c WHERE c.credit_card_id = :id AND c.currency = :currency",
            nativeQuery = true)
    Optional<List<CreditLine>> findByCreditLineCreditCardIdAndCreditLineCurrency(@Param("id") int id,
                                                                                 @Param("currency") String currency);
}
