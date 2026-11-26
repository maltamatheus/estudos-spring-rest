package br.com.testes.repositories;

import br.com.testes.domains.PessoaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepository extends JpaRepository<PessoaEntity,Long> {
    @Query("""
            select p from PessoaEntity p
            where p.nome = :nome
            """)
    PessoaEntity findByNome(String nome);
}
