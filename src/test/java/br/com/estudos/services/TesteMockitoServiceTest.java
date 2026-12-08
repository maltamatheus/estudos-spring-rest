package br.com.estudos.services;

import br.com.estudos.domains.TesteMockitoEntity;
import br.com.estudos.repositories.TestesMockitoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TesteMockitoServiceTest {
    TesteMockitoEntity entity;
    @InjectMocks
    TesteMockitoService service;
    @Mock
    TestesMockitoRepository repository;

    @Test
    void criaNovo(){
        /**
         * Preparação
         * Na preparação, eu configuro o comportamento dos mocks, ou seja, como eles devem funcionar
         */
        //Dada uma nova entidade
        TesteMockitoEntity novaEntidadeSemId = new TesteMockitoEntity("Novo Teste");
        when(repository.save(novaEntidadeSemId)).thenReturn(new TesteMockitoEntity(1l,"Novo Teste"));

        /**
         * Execução
         * Na execução eu informo a operação propriamente dita
         */
        TesteMockitoEntity resposta = service.criar(novaEntidadeSemId);

        /**
         * Validação
         * Na validação, validamos se o código cumpriu seu propósito
         */
        assertEquals(1l,resposta.getId());
        assertTrue(service.chamou);
    }

    @Test
    void achePeloId() {
        /**
         * Preparação
         * Na preparação eu configuro o comportamento dos mocks, ou seja, como eles devem funcionar
         */
        //Instancio a Entity
        TesteMockitoEntity entity = new TesteMockitoEntity(1l,"Teste");

        //Indico como o Mock deve funcionar
        when(repository.achePeloId(1l)).thenReturn(entity);

        /**
         * Execução
         * Na execução, eu informo a operação propriamente dita
         */
        TesteMockitoEntity resposta = service.achePeloId(1l);

        /**
         * Validações
         * Na parte de validações, faço as asserções que me interessem
         */

        assertEquals(1l,resposta.getId());
        assertTrue(service.chamou);
    }
    @Test
    void achePeloId2() {
        // Arrange (Preparação)
        TesteMockitoEntity entityMock = new TesteMockitoEntity(1L, "Teste");
        when(repository.achePeloId(1L)).thenReturn(entityMock);

        // Act (Execução)
        TesteMockitoEntity resultado = service.achePeloId(1L);

        // Assert (Verificação)
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Teste", resultado.getNome()); // Opcional: se houver getter para o nome
        assertTrue(service.chamou);
    }
}