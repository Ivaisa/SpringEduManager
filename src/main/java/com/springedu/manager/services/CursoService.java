package com.springedu.manager.services;

import com.springedu.manager.model.Curso;
import com.springedu.manager.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursoService {
    @Autowired
    private CursoRepository repository;

    public List<Curso> listarTodos() { return repository.findAll(); }
    public void guardar(Curso curso) { repository.save(curso); }
    public Curso buscarPorId(Long id) { return repository.findById(id).orElse(null); }
    public void eliminar(Long id) { repository.deleteById(id); }
}