package com.curso.crud.service;

import com.curso.crud.model.Curso;
import com.curso.crud.repository.CursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    // Guardar curso
    public Curso guardar(Curso curso) {
        return repository.save(curso);
    }

    // Listar cursos
    public List<Curso> listar() {
        return repository.findAll();
    }

    // Eliminar curso
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    // Obtener por id
    public Curso obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));
    }

    public Curso actualizar(Long id, Curso curso) {
        Curso existente = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        existente.setNombre(curso.getNombre());
        existente.setDescripcion(curso.getDescripcion());
        existente.setDuracion(curso.getDuracion());
        existente.setProfesor(curso.getProfesor());

        return repository.save(existente);
    }
}