package br.com.estudos.repositories;

import br.com.estudos.domains.TesteMockitoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TestesMockitoRepository extends JpaRepository<TesteMockitoEntity,Long> {
    @Query("""
            select t from TESTES t 
            where t.id = :id
            """)
    TesteMockitoEntity achePeloId(Long id);
}
