package br.com.testes.br.com.testes.estudos;

import br.com.testes.domains.PessoaEntity;
import br.com.testes.repositories.PessoaRepository;
import br.com.testes.services.impl.PessoaServiceImpl;
import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class PessoaEntityTest {

    @Autowired
    private PessoaRepository repository;

    @Autowired
    private PessoaServiceImpl serviceImpl;


    @Test
    @Sql("/sql/inserir-pessoas.sql")
    public void validaQueExisteNomeMatheus(){
        PessoaEntity retorno = serviceImpl.findByNome("TESTE 1");
        assertEquals("TESTE 1",retorno.getNome());
    }
}
