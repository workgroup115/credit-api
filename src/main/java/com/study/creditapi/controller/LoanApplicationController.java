package com.study.creditapi.controller;

import com.study.creditapi.dto.LoanRequest;
import com.study.creditapi.dto.LoanResponse;
import com.study.creditapi.entity.LoanStatus;
import com.study.creditapi.service.LoanApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanApplicationController {
    private final LoanApplicationService loanApplicationService;

    @PostMapping
    public ResponseEntity<LoanResponse> createLoan(@RequestBody LoanRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(loanApplicationService.createLoan(request));
    }

    @GetMapping
    public ResponseEntity<List<LoanResponse>> getAllLoans(){
        return ResponseEntity.ok(loanApplicationService.getAllLoans());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponse> getLoanById(@PathVariable Long id){
        return ResponseEntity.ok(loanApplicationService.getLoanById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<LoanResponse> updateStatus(@PathVariable Long id, @RequestParam LoanStatus status){
        return ResponseEntity.ok(loanApplicationService.updateLoanStatus(id, status));
    }
}
