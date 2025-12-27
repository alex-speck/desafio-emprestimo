package com.spring.alex_speck.desafio.emprestimos_api.commom.annotation;

import com.spring.alex_speck.desafio.emprestimos_api.commom.validator.CpfValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;


import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CpfValidator.class)
public @interface Cpf {

    String message() default "Cpf informado é invalido!";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
