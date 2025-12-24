package br.com.domus.app.service.despesa;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.domus.app.model.despesa.Despesa;
import br.com.domus.app.repository.despesa.DespesaRepository;
import br.com.domus.app.service.excecoes.RegraNegocio;

@Service
public class DespesaService {
    
    private final DespesaRepository despesaRepository;

    public DespesaService(DespesaRepository despesaRepository){
        this.despesaRepository = despesaRepository;
    }

    public Despesa criar(Despesa despesa){
        if(despesa.getDataEvento() == null || despesa.getDataVencimento() == null){
            throw new RegraNegocio("Despesa possui data inválida");
        }
        if(despesa.getDataEvento().isAfter(despesa.getDataVencimento())){
            throw new RegraNegocio("Data de evento não pode ser posterior a data de vencimento.");
        }
        if(despesa.getValor() == null || despesa.getValor().compareTo(BigDecimal.ZERO) < 0){
            throw new RegraNegocio("Despesa possui valor inválido");
        }
        return despesaRepository.save(despesa);
    }

    public List<Despesa> listar(){
        return despesaRepository.findAll();
    }

    public Despesa listarPorId(Long id){
        if(id == null){
            throw new RegraNegocio("ID " + id + " inválido.");
        }
        return despesaRepository.findById(id).orElseThrow( () -> new RegraNegocio("Despesa com ID " + id + " não encontrada."));
    }

    public Despesa atualizar(Long id, Despesa despesa){
        if(id == null || id <= 0){
            throw new RegraNegocio("ID " + id + " inválido.");
        }
        if(despesa.getDataEvento() == null || despesa.getDataVencimento() == null){
            throw new RegraNegocio("Despesa possui data inválida");
        }
        if(despesa.getDataEvento().isAfter(despesa.getDataVencimento())){
            throw new RegraNegocio("Data de evento não pode ser posterior a data de vencimento.");
        }
        if(despesa.getValor() == null || despesa.getValor().compareTo(BigDecimal.ZERO) < 0){
            throw new RegraNegocio("Despesa possui valor inválido");
        }
        Despesa despesaAtualizada = despesaRepository.findById(id).orElseThrow( () -> new RegraNegocio("Despesa com ID " + id + " não encontrada."));
        despesaAtualizada.setDataEvento(despesa.getDataEvento());
        despesaAtualizada.setDataVencimento(despesa.getDataVencimento());
        despesaAtualizada.setDescricao(despesa.getDescricao());
        despesaAtualizada.setValor(despesa.getValor());
        return despesaRepository.save(despesaAtualizada);
    }

    public void deletar(Long id){
        if(id == null || id <= 0){
            throw new RegraNegocio("ID " + id + " inválido.");
        }
        Despesa despesa = despesaRepository.findById(id).orElseThrow(() -> new RegraNegocio("Despesa com ID " + id + " não encontrada."));
        despesaRepository.delete(despesa);
    }
}
