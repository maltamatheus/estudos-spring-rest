package br.com.estudos.arquitetura.modelagem.valueobject;

import java.util.Objects;

public record Document(String value) {
    public Document(String value){
        this.value = Objects.requireNonNull(value,"Value must not be null");
        if (this.value.isBlank()){
            throw new IllegalArgumentException("Value must not be blank");
        }
    }

    public String toString(){
        return this.value;
    }
}
