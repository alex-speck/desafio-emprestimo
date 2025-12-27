package com.spring.alex_speck.desafio.emprestimos_api.service;

import com.spring.alex_speck.desafio.emprestimos_api.model.Customer;
import com.spring.alex_speck.desafio.emprestimos_api.model.CustomerLoan;
import com.spring.alex_speck.desafio.emprestimos_api.model.Loan;
import com.spring.alex_speck.desafio.emprestimos_api.model.enums.LoanType;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class LoanService {

    /*
    Conceder o empréstimo pessoal se o salário do cliente for igual ou inferior a R$ 3000.

    Conceder o empréstimo pessoal se o salário do cliente estiver entre R$ 3000 e R$ 5000,
        se o cliente tiver menos de 30 anos e residir em São Paulo (SP).

    Conceder o empréstimo consignado se o salário do cliente for igual ou superior a R$ 5000.

    Conceder o empréstimo com garantia se o salário do cliente for igual ou inferior a R$ 3000.

    Conceder o empréstimo com garantia se o salário do cliente estiver entre R$ 3000 e R$ 5000,
        se o cliente tiver menos de 30 anos e residir em São Paulo (SP).
    */

    public CustomerLoan getCustomerLoan(Customer customer){
        List<Loan> customerLoans = new ArrayList<>();

        // Conceder o empréstimo pessoal e com garantia se o salário do cliente for igual ou inferior a R$ 3000.
        if (customer.income() <= 3000) {
            customerLoans.add(new Loan(LoanType.PERSONAL));
            customerLoans.add(new Loan(LoanType.GUARANTEED));
        }

        /*
        Conceder o empréstimo pessoal e com garantia se o salário do cliente estiver entre R$ 3000 e R$ 5000,
        se o cliente tiver menos de 30 anos e residir em São Paulo (SP).
        */
        if ((customer.location().equals("SP") && customer.age() < 30) && (customer.income() >= 3000 && customer.income() <= 5000)) {
            customerLoans.add(new Loan(LoanType.PERSONAL));
            customerLoans.add(new Loan(LoanType.GUARANTEED));
        }

        // Conceder o empréstimo consignado se o salário do cliente for igual ou superior a R$ 5000.

        if (customer.income() >= 5000) {
            customerLoans.add(new Loan(LoanType.CONSIGNMENT));
        }

        return new CustomerLoan(customer.name(), customerLoans);
    }

}
