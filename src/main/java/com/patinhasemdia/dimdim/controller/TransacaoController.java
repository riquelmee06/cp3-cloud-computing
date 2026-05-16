package com.patinhasemdia.dimdim.controller;

import com.patinhasemdia.dimdim.model.Transacao;
import com.patinhasemdia.dimdim.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transacoes")
public class TransacaoController {

    @Autowired
    private TransacaoRepository repository;

    @GetMapping
    public List<Transacao> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Transacao criar(@RequestBody Transacao t) {
        return repository.save(t);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transacao> atualizar(@PathVariable Long id, @RequestBody Transacao dados) {
        return repository.findById(id).map(t -> {
            t.setDescricao(dados.getDescricao());
            t.setValor(dados.getValor());
            t.setTipo(dados.getTipo());
            return ResponseEntity.ok(repository.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}