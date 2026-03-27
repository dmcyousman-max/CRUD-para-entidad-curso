package com.curso.crud.controller;

import com.curso.crud.model.Curso;
import com.curso.crud.service.CursoService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

        import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService service;

    public CursoController(CursoService service) {
        this.service = service;
    }

    // Crear curso
    @PostMapping
    public Curso guardar(@Valid @RequestBody Curso curso) {
        return service.guardar(curso);
    }

    // Listar cursos
    @GetMapping
    public List<Curso> listar() {
        return service.listar();
    }

    // Buscar por id
    @GetMapping("/{id}")
    public Curso obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    // Actualizar
    @PutMapping("/{id}")
    public Curso actualizar(@PathVariable Long id, @Valid @RequestBody Curso curso) {
        return service.actualizar(id, curso);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}