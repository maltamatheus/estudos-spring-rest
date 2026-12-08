package br.com.estudos.controllers;

import br.com.estudos.domains.TesteMockitoEntity;
import br.com.estudos.repositories.TestesMockitoRepository;
import br.com.estudos.services.TesteMockitoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TesteMockitoControllerTest {
    //Classe que será testada
    @InjectMocks
    private TesteMockitoController controller;
    @Mock
    private TesteMockitoService service;

    private TesteMockitoEntity mockEntity;
    @Test
    void achandoPeloId() {
        //Preparação
        mockEntity = new TesteMockitoEntity(1l,"Teste Controller");

        when(service.achePeloId(Mockito.anyLong()))
                .thenReturn(mockEntity);

        //Execução
        ResponseEntity<TesteMockitoEntity> resposta = controller.achandoPeloId(1l);

        //Validação
        assertNotNull(resposta.getBody().getId());
        assertEquals(HttpStatus.OK,resposta.getStatusCode());
    }
}