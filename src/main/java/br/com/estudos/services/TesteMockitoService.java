package br.com.estudos.services;

import br.com.estudos.domains.TesteMockitoEntity;
import br.com.estudos.repositories.TestesMockitoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TesteMockitoService {
    @Autowired
    private TestesMockitoRepository repository;

    public boolean chamou;

    public TesteMockitoEntity achePeloId(Long id){
        this.chamou = true;
        TesteMockitoEntity teste = repository.achePeloId(id);
        return teste;
    }

    public TesteMockitoEntity criar(TesteMockitoEntity entity){
        System.out.println("Passou pelo método");
        this.chamou = true;
        TesteMockitoEntity novo = repository.save(entity);
        return novo;
    }
}
