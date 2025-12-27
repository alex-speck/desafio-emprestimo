package com.spring.alex_speck.desafio.emprestimos_api.model;

import com.spring.alex_speck.desafio.emprestimos_api.model.enums.LoanType;

public class Loan {

    private LoanType type;
    private Integer interestRate;

    public Loan(LoanType type){
        this.type = type;

        if (type == LoanType.PERSONAL) this.interestRate = 4;
        if (type == LoanType.GUARANTEED) this.interestRate = 3;
        if (type == LoanType.CONSIGNMENT) this.interestRate = 2;
    }

    public LoanType getType() {
        return type;
    }

    public void setType(LoanType type) {
        this.type = type;
    }

    public Integer getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Integer interestRate) {
        this.interestRate = interestRate;
    }
}
