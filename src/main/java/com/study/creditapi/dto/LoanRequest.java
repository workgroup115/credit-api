package com.study.creditapi.dto;

public record LoanRequest(
        Long customerId,
        Double amount,
        String purpose
) {}
