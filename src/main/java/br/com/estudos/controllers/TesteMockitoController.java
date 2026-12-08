package br.com.estudos.controllers;

import br.com.estudos.domains.TesteMockitoEntity;
import br.com.estudos.services.TesteMockitoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/testes-mockito")
public class TesteMockitoController {

    @Autowired
    private TesteMockitoService service;

    @GetMapping("/ache-pelo-id/{id}")
    public ResponseEntity<TesteMockitoEntity> achandoPeloId(@PathVariable Long id){
        TesteMockitoEntity retorno = service.achePeloId(id);
        return ResponseEntity.ok(retorno);
    }
}
