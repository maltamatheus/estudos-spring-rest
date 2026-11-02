package br.com.testes.br.com.testes.arquitetura.modelagem;

import br.com.estudos.arquitetura.modelagem.Customer;
import br.com.estudos.arquitetura.modelagem.exceptions.CustomerArchivedException;
import br.com.estudos.arquitetura.modelagem.valueobject.CustomerId;
import br.com.estudos.arquitetura.modelagem.valueobject.FullName;
import br.com.estudos.arquitetura.modelagem.valueobject.LoyaltyPoints;
import br.com.estudos.arquitetura.utility.IdGenerator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public class CustomerTest {
    @Test
    void givenInvalidEmailWhenTryCreatingCustomerShouldLaunchException(){
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() ->{
                    new Customer(
                            new CustomerId(),
                            new FullName("Matheus","Malta"),
                            LocalDate.of(1980,6,26),
                            "maltamatheusgmail.com",
                            "11981332765",
                            "307031081",
                            true,
                            OffsetDateTime.now());
                });
    }
    @Test
    void givenInvalidEmailWhenTryUpdateCustomerShouldLaunchException(){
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
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> {
                    customer.changeEmail("testYourMight");
        });
    }
    @Test
    public void testingCustomer(){
        Customer customer = new Customer(
                new CustomerId(IdGenerator.generateTimeBasedUUID()),
                new FullName("Matheus","Malta"),
                LocalDate.of(1980,6,26),
                "maltamatheus@gmail.com",
                "11981332765",
                "307031081",
                true,
                OffsetDateTime.now()
        );

        customer.addLoyaltyPoints(new LoyaltyPoints(10));

        System.out.println(customer.getId());

        System.out.println(IdGenerator.generateTimeBasedUUID());

        System.out.println(customer.toString());
    }

    @Test
    void givenUnarchivedCustomerWhenArchiveShouldAnonymize(){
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
        customer.archive();
        Assertions.assertWith(customer,
                c -> Assertions.assertThat(c.getFullName().toString()).isEqualTo("Anonymous Anonymous"),
                c -> Assertions.assertThat(c.getEmail()).isNotEqualTo("maltamatheus@gmail.com"),
                c -> Assertions.assertThat(c.getPhone()).isEqualTo("000-000-0000"),
                c -> Assertions.assertThat(c.getDocument()).isEqualTo("000-00-0000"),
                c -> Assertions.assertThat(c.getBirthDate()).isNull());
    }

    @Test
    void givenArchivedCustomerWhenTryToArchiveShouldGenerateException() {
        Customer customer = new Customer(
                new CustomerId(IdGenerator.generateTimeBasedUUID()),
                new FullName("Anonymous", "Anonymous"),
                null,
                "anonymous@anonymous.com",
                "000-000-0000",
                "000-00-0000",
                false,
                true,
                OffsetDateTime.now(),
                OffsetDateTime.now(),
                new LoyaltyPoints(10)
        );

        Assertions.assertThatExceptionOfType(CustomerArchivedException.class)
                .isThrownBy(()-> {
                    customer.archive();
                });
    }
}
