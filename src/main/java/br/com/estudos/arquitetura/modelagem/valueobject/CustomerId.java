package br.com.estudos.arquitetura.modelagem.valueobject;

import br.com.estudos.arquitetura.utility.IdGenerator;

import java.util.Objects;
import java.util.UUID;

public record CustomerId(UUID value){
    public CustomerId() {
        this(IdGenerator.generateTimeBasedUUID());
    }

    public CustomerId(UUID value){
        Objects.requireNonNull(value);
        this.value = value;
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
