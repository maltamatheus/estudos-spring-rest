package br.com.estudos.services;

import br.com.estudos.domains.TesteMockitoEntity;
import br.com.estudos.repositories.TestesMockitoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TesteMockitoService {
    @Autowired
    private TestesMockitoRepository repository;

    public boolean chamou = true;

    public TesteMockitoEntity achePeloId(Long id){
        System.out.println("Chamou a service");
        this.chamou = true;
        TesteMockitoEntity teste = repository.achePeloId(id);
        return teste;
    }
}
