package com.spring.alex_speck.desafio.emprestimos_api.model;

import com.spring.alex_speck.desafio.emprestimos_api.commom.annotation.Cpf;
import jakarta.validation.constraints.Size;

public record Customer(int age,
                       @Size(min = 11, max = 14, message = "Cpf precisa incluir 11 números!")
                       @Cpf
                       String cpf,
                       String name,
                       float income,
                       String location) {



}
