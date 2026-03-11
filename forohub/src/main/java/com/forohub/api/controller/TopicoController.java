package com.forohub.api.controller;

import com.forohub.api.model.Topico;
import com.forohub.api.repository.TopicoRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Topico crearTopico(@RequestBody Topico topico) {
        topico.setFechaCreacion(LocalDateTime.now());
        return repository.save(topico);
    }

    @GetMapping
    public List<Topico> listarTopicos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Topico obtenerTopico(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminarTopico(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
