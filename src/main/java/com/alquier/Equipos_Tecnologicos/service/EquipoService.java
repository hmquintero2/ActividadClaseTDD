package com.alquier.Equipos_Tecnologicos.service;

import com.alquier.Equipos_Tecnologicos.dto.EquipoDTO;
import com.alquier.Equipos_Tecnologicos.model.Equipo;
import com.alquier.Equipos_Tecnologicos.repository.EquipoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EquipoService {

    private final EquipoRepository repository;
    private final ProductoValidacionService validacionService;

    public Equipo crear(EquipoDTO dto) {
        if (!validacionService.precioEsValido(dto)) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        Equipo equipo = new Equipo(null, dto.nombre(), dto.categoria(), dto.precioAlquilerDia(), true);
        return repository.save(equipo);
    }

    public List<Equipo> listar() {
        return repository.findAll();
    }

    public Optional<Equipo> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Optional<Equipo> actualizar(Long id, EquipoDTO dto) {
        return repository.findById(id).map(equipo -> {
            equipo.setNombre(dto.nombre());
            equipo.setCategoria(dto.categoria());
            equipo.setPrecioAlquilerDia(dto.precioAlquilerDia());
            return repository.save(equipo);
        });
    }

    public boolean eliminar(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}