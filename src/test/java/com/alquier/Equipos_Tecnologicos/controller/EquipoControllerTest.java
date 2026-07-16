package com.alquier.Equipos_Tecnologicos.controller;

import com.alquier.Equipos_Tecnologicos.dto.EquipoDTO;
import com.alquier.Equipos_Tecnologicos.model.Equipo;
import com.alquier.Equipos_Tecnologicos.service.EquipoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EquipoController.class)
class EquipoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private EquipoService service;

    @Test
    void listarEquipos_deberiaRetornar200ConLista() throws Exception {
        Equipo e1 = new Equipo(1L, "Laptop Dell", "Computo", 15.0, true);
        when(service.listar()).thenReturn(List.of(e1));

        mockMvc.perform(get("/api/equipos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Laptop Dell"));
    }

    @Test
    void crearEquipo_deberiaRetornar201() throws Exception {
        EquipoDTO nuevo = new EquipoDTO("Proyector Epson", "Video", 20.0);
        Equipo guardado = new Equipo(1L, "Proyector Epson", "Video", 20.0, true);
        when(service.crear(any(EquipoDTO.class))).thenReturn(guardado);

        mockMvc.perform(post("/api/equipos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(nuevo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void crearEquipo_conPrecioNegativo_deberiaRetornar400() throws Exception {
        EquipoDTO invalido = new EquipoDTO("Camara Sony", "Foto", -10.0);
        when(service.crear(any(EquipoDTO.class)))
                .thenThrow(new IllegalArgumentException("El precio no puede ser negativo"));

        mockMvc.perform(post("/api/equipos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalido)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void obtenerPorId_cuandoExiste_deberiaRetornar200() throws Exception {
        Equipo e1 = new Equipo(1L, "Laptop Dell", "Computo", 15.0, true);
        when(service.obtenerPorId(1L)).thenReturn(Optional.of(e1));

        mockMvc.perform(get("/api/equipos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Laptop Dell"));
    }

    @Test
    void obtenerPorId_cuandoNoExiste_deberiaRetornar404() throws Exception {
        when(service.obtenerPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/equipos/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void actualizarEquipo_cuandoExiste_deberiaRetornar200() throws Exception {
        Equipo actualizado = new Equipo(1L, "Laptop Dell HP", "Computo", 18.0, true);
        when(service.actualizar(eq(1L), any(EquipoDTO.class))).thenReturn(Optional.of(actualizado));

        mockMvc.perform(put("/api/equipos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new EquipoDTO("Laptop Dell HP", "Computo", 18.0))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Laptop Dell HP"));
    }

    @Test
    void actualizarEquipo_cuandoNoExiste_deberiaRetornar404() throws Exception {
        when(service.actualizar(eq(99L), any(EquipoDTO.class))).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/equipos/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new EquipoDTO("X", "Y", 1.0))))
                .andExpect(status().isNotFound());
    }

    @Test
    void eliminarEquipo_cuandoExiste_deberiaRetornar204() throws Exception {
        when(service.eliminar(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/equipos/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void eliminarEquipo_cuandoNoExiste_deberiaRetornar404() throws Exception {
        when(service.eliminar(99L)).thenReturn(false);

        mockMvc.perform(delete("/api/equipos/99"))
                .andExpect(status().isNotFound());
    }
}