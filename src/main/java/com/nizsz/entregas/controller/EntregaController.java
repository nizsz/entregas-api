package com.nizsz.entregas.controller;

import com.nizsz.entregas.model.Entrega;
import com.nizsz.entregas.repository.EntregaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;


@RestController 
@RequestMapping("/entregas")
public class EntregaController {
    private final EntregaRepository repository;

    public EntregaController(EntregaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Entrega> listarEntregas() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<Entrega> criarEntrega(@RequestBody Entrega entrega) {
        Entrega novaEntrega = repository.save(entrega);
        return new ResponseEntity<>(novaEntrega, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Entrega> atualizarEntrega(@PathVariable Long id, @RequestBody Entrega dados) {
        return repository.findById(id).map(existente -> {
          if(dados.getBairro() != null){
            existente.setBairro(dados.getBairro());
          }
          if(dados.getStatus() != null){
            existente.setStatus(dados.getStatus());
          }
          if(dados.getValor() != null){
            existente.setValor(dados.getValor());
          }
          if(dados.getData() != null){
            existente.setData(dados.getData());
          }
          repository.save(existente);
          return ResponseEntity.ok(existente);
        }).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEntrega(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}