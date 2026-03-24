package com.upiiz.materias.controllers;

import com.upiiz.materias.dto.MateriaDTO;
import com.upiiz.materias.services.MateriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/materias")
public class MateriaController {

    private final MateriaService materiaService;

    public MateriaController(MateriaService materiaService) {
        this.materiaService = materiaService;
    }

    // GET /materias → Listado
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("materias", materiaService.obtenerTodas());
        return "listado";
    }

    // GET /materias/nueva → Formulario crear
    @GetMapping("/nueva")
    public String formularioCrear(Model model) {
        model.addAttribute("materia", new MateriaDTO());
        return "formulario-crear";
    }

    // POST /materias/nueva → Guardar nueva materia
    @PostMapping("/nueva")
    public String guardar(@ModelAttribute MateriaDTO materiaDTO) {
        materiaService.crear(materiaDTO);
        return "redirect:/materias";
    }

    // GET /materias/editar/{id} → Formulario editar
    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Optional<MateriaDTO> materia = materiaService.obtenerPorId(id);
        if (materia.isPresent()) {
            model.addAttribute("materia", materia.get());
            return "formulario-actualizar";
        }
        return "redirect:/materias";
    }

    // POST /materias/editar/{id} → Actualizar materia
    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute MateriaDTO materiaDTO) {
        materiaService.actualizar(id, materiaDTO);
        return "redirect:/materias";
    }

    // GET /materias/eliminar/{id} → Pantalla de confirmación
    @GetMapping("/eliminar/{id}")
    public String formularioEliminar(@PathVariable Long id, Model model) {
        Optional<MateriaDTO> materia = materiaService.obtenerPorId(id);
        if (materia.isPresent()) {
            model.addAttribute("materia", materia.get());
            return "formulario-eliminiar";
        }
        return "redirect:/materias";
    }

    // POST /materias/eliminar/{id} → Confirmar eliminación
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        materiaService.eliminar(id);
        return "redirect:/materias";
    }
}

