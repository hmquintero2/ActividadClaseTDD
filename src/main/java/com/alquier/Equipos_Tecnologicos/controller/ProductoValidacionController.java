package com.alquier.Equipos_Tecnologicos.controller;



import com.alquier.Equipos_Tecnologicos.dto.EquipoDTO;
import com.alquier.Equipos_Tecnologicos.service.ProductoValidacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ProductoValidacionController {

    private final ProductoValidacionService validacionService;

    @PostMapping("/validar")
    public ResponseEntity<String> validar(@RequestBody EquipoDTO equipo) {
        if (!validacionService.precioEsValido(equipo)) {
            return ResponseEntity.badRequest().body("El precio no puede ser negativo");
        }
        return ResponseEntity.ok("Producto válido");
    }
}