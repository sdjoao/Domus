package br.com.domus.app.repository.relatorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.domus.app.model.relatorio.RelatorioModel;

@Repository
public interface RelatorioRepository extends JpaRepository<RelatorioModel, Long> {
    
}
