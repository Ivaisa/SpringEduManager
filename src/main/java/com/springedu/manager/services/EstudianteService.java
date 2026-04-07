package com.springedu.manager.services;

import com.springedu.manager.model.Estudiante;
import com.springedu.manager.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstudianteService {
    @Autowired
    private EstudianteRepository repository;

    public List<Estudiante> listarTodos() { return repository.findAll(); }
    public void guardar(Estudiante e) { repository.save(e); }
    public Estudiante buscarPorId(Long id) { return repository.findById(id).orElse(null); }
    public void eliminar(Long id) { repository.deleteById(id); }
}