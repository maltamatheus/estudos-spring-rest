package br.com.testes.br.com.testes.estudos.modelagem;

import br.com.estudos.modelagem.Customer;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public class CustomerTest {
    @Test
    public void testingCustomer(){
        Customer customer = new Customer(
                UUID.randomUUID(),
                "Matheus Malta",
                LocalDate.of(1980,6,26),
                "maltamatheus@gmail.com",
                "11981332765",
                "307031081",
                true,
                OffsetDateTime.now()
        );

        customer.addLoyaltyPoints(10);

        System.out.println(customer.toString());
    }
}
