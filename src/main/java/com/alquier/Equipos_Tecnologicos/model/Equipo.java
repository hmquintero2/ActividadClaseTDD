package com.alquier.Equipos_Tecnologicos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "equipos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String categoria;
    private Double precioAlquilerDia;
    private boolean disponible = true;
}