package br.com.domus.app.repository.membro;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.domus.app.model.membro.Membro;

@Repository
public interface MembroRepository extends JpaRepository<Membro, Long>{
    
}
