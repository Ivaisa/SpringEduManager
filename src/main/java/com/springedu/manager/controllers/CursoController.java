package com.springedu.manager.controllers;

import com.springedu.manager.model.Curso;
import com.springedu.manager.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cursos", service.listarTodos());
        return "cursos-lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("curso", new Curso());
        return "cursos-form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Curso curso) {
        service.guardar(curso);
        return "redirect:/cursos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/cursos";
    }
}