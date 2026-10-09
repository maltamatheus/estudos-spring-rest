package br.com.testes.controllers;

import br.com.testes.domains.Produto;
import br.com.testes.exceptions.ValorInvalidoException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/exceptions")
public class TesteExceptionsController {

    @PostMapping
    public ResponseEntity<Produto> retirarProdutoEstoque(@RequestBody Produto produto){
        return null;
    }

    @PostMapping("/teste1")
    public ResponseEntity<Integer> teste1(@RequestBody String s1) throws ValorInvalidoException {
        Integer valor = null;
        try {
            valor = Integer.valueOf(s1);
        } catch (NumberFormatException e) {
            throw new ValorInvalidoException("Houve um erro no seu processamento");
        }

        return ResponseEntity.ok(valor);
    }

    @PostMapping("/teste2")
    public ResponseEntity<String> teste2(@RequestBody String s1){
        return ResponseEntity.ok(s1);
    }
}
