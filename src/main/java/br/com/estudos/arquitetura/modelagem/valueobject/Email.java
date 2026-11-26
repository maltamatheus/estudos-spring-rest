package br.com.estudos.arquitetura.modelagem.valueobject;

import br.com.estudos.arquitetura.validators.FieldValidations;

import java.util.Objects;

public record Email(String value) {
    public Email(String value){
        this.value = Objects.requireNonNull(value,"Value must not be null");
        FieldValidations.validateEmail(this.value,"Value must be a valid e-mail");
    }

    public String toString(){
        return this.value;
    }
}
