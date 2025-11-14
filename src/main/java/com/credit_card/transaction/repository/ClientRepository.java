package com.credit_card.transaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.credit_card.transaction.entity.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {

}
