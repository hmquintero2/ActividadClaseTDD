package com.alquier.Equipos_Tecnologicos.service;

import com.alquier.Equipos_Tecnologicos.dto.EquipoDTO;
import org.springframework.stereotype.Service;

@Service
public class ProductoValidacionService {

    public boolean precioEsValido(EquipoDTO equipo) {
        return equipo.precioAlquilerDia() != null && equipo.precioAlquilerDia() >= 0;
    }
}