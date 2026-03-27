package com.study.creditapi.service;

import com.study.creditapi.dto.LoanRequest;
import com.study.creditapi.dto.LoanResponse;
import com.study.creditapi.entity.Customer;
import com.study.creditapi.entity.LoanApplication;
import com.study.creditapi.entity.LoanStatus;
import com.study.creditapi.exception.ResourceNotFoundException;
import com.study.creditapi.repository.CustomerRepository;
import com.study.creditapi.repository.LoanApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanApplicationService {
    private final CustomerRepository customerRepository;
    private final LoanApplicationRepository loanApplicationRepository;

    public LoanResponse createLoan(LoanRequest request){
        Customer customer = customerRepository
                .findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + request.customerId()));

        LoanApplication application = LoanApplication
                .builder()
                .customer(customer)
                .amount(request.amount())
                .purpose(request.purpose())
                .status(LoanStatus.PENDING)
                .build();

        return toResponse(loanApplicationRepository.save(application));
    }

    public List<LoanResponse> getAllLoans(){
        return loanApplicationRepository
                .findAllWithCustomer()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public LoanResponse getLoanById(Long id){
        return loanApplicationRepository
                .findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found with id: " + id));
    }

    public LoanResponse updateLoanStatus(Long id, LoanStatus newStatus){
        LoanApplication application = loanApplicationRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan application not found with id:" + id));
        application.setStatus(newStatus);
        return toResponse(loanApplicationRepository.save(application));
    }

    private LoanResponse toResponse(LoanApplication application){
        return new LoanResponse(
                application.getId(),
                application.getCustomer().getId(),
                application.getCustomer().getName(),
                application.getAmount(),
                application.getPurpose(),
                application.getStatus(),
                application.getCreatedAt(),
                application.getUpdatedAt()
        );
    }
}
