package com.study.creditapi.dto;

import java.time.LocalDateTime;

public record CustomerResponse(
        Long id,
        String name,
        String email,
        String country,
        Double balance,
        LocalDateTime createdAt
) {}
