package br.com.estudos.domains;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity(name="TESTES")
@Table(name="TAB_TESTES_MOCKITO")
@Data
@AllArgsConstructor
public class TesteMockitoEntity {
    @Id
    private Long id;
    private String nome;
}
