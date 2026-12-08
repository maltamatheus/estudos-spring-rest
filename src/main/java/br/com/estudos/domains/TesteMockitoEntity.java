package br.com.estudos.domains;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name="TESTES")
@Table(name="TAB_TESTES_MOCKITO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TesteMockitoEntity {
    @Id
    private Long id;
    private String nome;

    public TesteMockitoEntity(String nome){
        this.nome = nome;
    }
}
