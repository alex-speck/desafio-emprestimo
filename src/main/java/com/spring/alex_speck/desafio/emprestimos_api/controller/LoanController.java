package com.spring.alex_speck.desafio.emprestimos_api.controller;

import com.spring.alex_speck.desafio.emprestimos_api.model.Customer;
import com.spring.alex_speck.desafio.emprestimos_api.model.CustomerLoan;
import com.spring.alex_speck.desafio.emprestimos_api.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @PostMapping("/customer-loans")
    public ResponseEntity<CustomerLoan> getCustomerLoan(@Valid @RequestBody Customer customer){
        return ResponseEntity.ok(service.getCustomerLoan(customer));
    }
}
