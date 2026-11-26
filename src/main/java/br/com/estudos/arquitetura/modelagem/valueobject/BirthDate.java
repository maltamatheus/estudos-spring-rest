package br.com.estudos.arquitetura.modelagem.valueobject;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public record BirthDate(LocalDate value) {
    public BirthDate(LocalDate value){
        this.value = Objects.requireNonNull(value,"Value must not be null");
        if(value.compareTo(LocalDate.now()) > 0){
            throw new IllegalArgumentException("Value must not be after today");
        }
    }

    public Integer age(){
        return Math.toIntExact(ChronoUnit.YEARS.between(this.value,LocalDate.now()));
    }

    public String toString(){
        return this.value.toString();
    }
}
