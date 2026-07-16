package com.alquier.Equipos_Tecnologicos.controller;

import com.alquier.Equipos_Tecnologicos.dto.EquipoDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ProductoValidacionControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @Test
    void deberiaRechazarProductoConPrecioNegativo() throws Exception {
        EquipoDTO equipo = new EquipoDTO("Laptop Dell", "Computo", -500.0);

        mockMvc.perform(post("/api/productos/validar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(equipo)))
                .andExpect(status().isBadRequest());
    }
}