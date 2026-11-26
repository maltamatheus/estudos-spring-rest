package br.com.testes.services;

import br.com.testes.domains.PessoaEntity;
import org.springframework.stereotype.Service;

@Service
public interface PessoaService {
    PessoaEntity findByNome(String nome);
}
