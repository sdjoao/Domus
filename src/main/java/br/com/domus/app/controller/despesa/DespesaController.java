package br.com.domus.app.controller.despesa;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.domus.app.model.despesa.Despesa;
import br.com.domus.app.service.despesa.DespesaService;

@RestController
@RequestMapping("/despesa")
public class DespesaController {

    private final DespesaService despesaService;

    public DespesaController(DespesaService despesaService){
        this.despesaService = despesaService;
    }
    
    @PostMapping
    public ResponseEntity<Despesa> criar(@RequestBody Despesa despesa){
        Despesa novaDespesa = despesaService.criar(despesa);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaDespesa);
    }

    @GetMapping
    public ResponseEntity<List<Despesa>> listar(){
        List<Despesa> despesas = despesaService.listar();
        return ResponseEntity.status(HttpStatus.OK).body(despesas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Despesa> listarPorId(@PathVariable Long id){
        Despesa despesa = despesaService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(despesa);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Despesa> atualizar(@PathVariable Long id, @RequestBody Despesa despesa){
        Despesa despesaAtualizada = despesaService.atualizar(id, despesa);
        return ResponseEntity.status(HttpStatus.OK).body(despesaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        despesaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
