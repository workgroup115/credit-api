package com.study.creditapi.repository;

import com.study.creditapi.entity.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
    List<LoanApplication> findByCustomerId(Long customerId);
    @Query("SELECT la FROM LoanApplication la JOIN FETCH la.customer")
    List<LoanApplication> findAllWithCustomer();
}
