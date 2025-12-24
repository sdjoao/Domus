package br.com.domus.app.repository.despesa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.domus.app.model.despesa.Despesa;

@Repository
public interface DespesaRepository extends JpaRepository<Despesa, Long>{
    
}
