package br.com.estudos.arquitetura.validators;

import org.apache.commons.validator.routines.EmailValidator;

import java.util.Objects;

public class FieldValidations {
    private FieldValidations(){}

    public static void validateEmail(String email){
        validateEmail(email,null);
    }

    public static void validateEmail(String email, String errorMessage){
        Objects.requireNonNull(email);
        if(email.isBlank()){
            throw new IllegalArgumentException(errorMessage);
        }

        if (!EmailValidator.getInstance().isValid(email)){
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
