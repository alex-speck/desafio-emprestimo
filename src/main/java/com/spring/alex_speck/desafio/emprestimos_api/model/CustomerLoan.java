package com.spring.alex_speck.desafio.emprestimos_api.model;

import java.util.List;

public class CustomerLoan {

    private String customer;
    private List<Loan> loans;

    public CustomerLoan() {
    }

    public CustomerLoan(String customer, List<Loan> loans) {
        this.customer = customer;
        this.loans = loans;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }
}
