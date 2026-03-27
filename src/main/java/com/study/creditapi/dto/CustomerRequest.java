package com.study.creditapi.dto;

public record CustomerRequest(
    String name,
    String email,
    String country,
    Double balance
){}
