package com.spring.alex_speck.desafio.emprestimos_api.commom.validator;

import com.spring.alex_speck.desafio.emprestimos_api.commom.annotation.Cpf;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;
import java.util.stream.Collectors;

public class CpfValidator implements ConstraintValidator<Cpf, String> {
    @Override
    public boolean isValid(String document, ConstraintValidatorContext constraintValidatorContext) {
        // converter para lista de inteiros
        List<Integer> documentList = document.replaceAll("\\D", "")
                .chars()
                .map(Character::getNumericValue)
                .boxed()
                .collect(Collectors.toList());

        // validar documento com todos dígitos iguais
        boolean allEqual = documentList.stream().allMatch(d -> d.equals(documentList.get(0)));
        if (allEqual) return false;

        return cpfIsValid(documentList);
    }


    private boolean cpfIsValid(List<Integer> cpfList) {

        // validar dígitos verificadores
        int primeiroDigito = calcularDigitoCpf(cpfList, 9);
        int segundoDigito = calcularDigitoCpf(cpfList, 10);

        return primeiroDigito == cpfList.get(9) && segundoDigito == cpfList.get(10);
    }

    private int calcularDigitoCpf(List<Integer> cpfList, int posicao) {
        int soma = 0;
        int multiplicador = 2;

        for (int i = posicao - 1; i >= 0; i--) {
            soma += cpfList.get(i) * multiplicador;
            multiplicador++;
        }

        int resultado = (soma * 10) % 11;
        return resultado == 10 ? 0 : resultado;
    }
}
