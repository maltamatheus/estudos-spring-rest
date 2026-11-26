package br.com.testes.services.impl;

import br.com.testes.domains.PessoaEntity;
import br.com.testes.repositories.PessoaRepository;
import br.com.testes.services.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;

public class PessoaServiceImpl implements PessoaService {

    @Autowired
    private PessoaRepository repository;

    @Override
    public PessoaEntity findByNome(String nome) {
        return repository.findByNome(nome);
    }
}
