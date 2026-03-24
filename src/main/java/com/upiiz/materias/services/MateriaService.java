package com.upiiz.materias.services;

import com.upiiz.materias.dto.MateriaDTO;
import com.upiiz.materias.models.Materia;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MateriaService {

    private final List<Materia> materias = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(1);

    public MateriaService() {
        // Datos iniciales de ejemplo
        materias.add(new Materia(contador.getAndIncrement(), "Cálculo Diferencial", 5));
        materias.add(new Materia(contador.getAndIncrement(), "Programación Orientada a Objetos", 4));
        materias.add(new Materia(contador.getAndIncrement(), "Álgebra Lineal", 4));
        materias.add(new Materia(contador.getAndIncrement(), "Bases de Datos", 5));
    }

    // Convertir Materia -> MateriaDTO
    private MateriaDTO toDTO(Materia m) {
        return new MateriaDTO(m.getId(), m.getNombre(), m.getCreditos());
    }

    // Obtener todas las materias
    public List<MateriaDTO> obtenerTodas() {
        List<MateriaDTO> lista = new ArrayList<>();
        for (Materia m : materias) {
            lista.add(toDTO(m));
        }
        return lista;
    }

    // Obtener por ID
    public Optional<MateriaDTO> obtenerPorId(Long id) {
        return materias.stream()
                .filter(m -> m.getId().equals(id))
                .map(this::toDTO)
                .findFirst();
    }

    // Crear nueva materia
    public void crear(MateriaDTO dto) {
        Materia nueva = new Materia(contador.getAndIncrement(), dto.getNombre(), dto.getCreditos());
        materias.add(nueva);
    }

    // Actualizar materia existente
    public boolean actualizar(Long id, MateriaDTO dto) {
        for (Materia m : materias) {
            if (m.getId().equals(id)) {
                m.setNombre(dto.getNombre());
                m.setCreditos(dto.getCreditos());
                return true;
            }
        }
        return false;
    }

    // Eliminar materia
    public boolean eliminar(Long id) {
        return materias.removeIf(m -> m.getId().equals(id));
    }
}