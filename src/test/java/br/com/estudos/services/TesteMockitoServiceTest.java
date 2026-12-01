package br.com.estudos.services;

import br.com.estudos.domains.TesteMockitoEntity;
import br.com.estudos.repositories.TestesMockitoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class TesteMockitoServiceTest {
    TesteMockitoEntity entity;
//    @Mock
    TesteMockitoService service;

    @Mock
    TestesMockitoRepository repository;

    @BeforeEach
    public void init(){
        entity = new TesteMockitoEntity(1l,"Teste");
        repository = Mockito.mock(TestesMockitoRepository.class);
        service = Mockito.mock(TesteMockitoService.class);
    }

    @Test
    void achePeloId() {
        Mockito.when(service.achePeloId(1l))
                        .thenReturn(new TesteMockitoEntity(1l,"Teste"));
        assertEquals(1l,entity.getId());
//        assertTrue(service.chamou);
    }
}