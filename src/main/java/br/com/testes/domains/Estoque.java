package br.com.testes.domains;

import java.util.Set;

public class Estoque {
    private Set<Produto> produtos;

    public Estoque(){
        this.produtos.add(new Produto("P1",10));
        this.produtos.add(new Produto("P2",5));
        this.produtos.add(new Produto("P3",2));
    }
}
