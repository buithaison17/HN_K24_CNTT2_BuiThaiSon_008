package com.banking.models.repositories;

import com.banking.models.entities.TermDeposit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TermDepositRepository extends JpaRepository<TermDeposit, Long> {
}
