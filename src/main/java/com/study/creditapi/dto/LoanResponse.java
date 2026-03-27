package com.study.creditapi.dto;

import com.study.creditapi.entity.LoanStatus;

import java.time.LocalDateTime;

public record LoanResponse(
        Long id,
        Long customerId,
        String customerName,
        Double amount,
        String purpose,
        LoanStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
