package com.study.creditapi.service;

import com.study.creditapi.dto.CustomerRequest;
import com.study.creditapi.dto.CustomerResponse;
import com.study.creditapi.entity.Customer;
import com.study.creditapi.exception.ResourceNotFoundException;
import com.study.creditapi.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerResponse createCustomer(CustomerRequest request){
        Customer customer = Customer.builder()
                .name(request.name())
                .email(request.email())
                .country(request.country())
                .balance(request.balance())
                .build();
        return this.toResponse(customerRepository.save(customer));
    }

    public List<CustomerResponse> getAllCustomers(){
        return customerRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CustomerResponse getCustomerById(Long id){
        return customerRepository
                .findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }

    private CustomerResponse toResponse(Customer customer){
        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getCountry(),
                customer.getBalance(),
                customer.getCreatedAt()
        );
    }
}
