package br.com.estudos.arquitetura.modelagem.testes;

import br.com.estudos.arquitetura.modelagem.Customer;
import br.com.estudos.arquitetura.modelagem.valueobject.CustomerId;
import br.com.estudos.arquitetura.modelagem.valueobject.FullName;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public class TestesGerais {

    public static void main(String args[]){
        Customer customer = new Customer(
                new CustomerId(),
                new FullName("Matheus","Malta"),
                LocalDate.of(1980,6,26),
                "maltamatheus@gmail.com",
                "11981332765",
                "307031081",
                true,
                OffsetDateTime.now()
        );
//        System.out.println(customer.toString());

//        customer.archive();
    }

}
