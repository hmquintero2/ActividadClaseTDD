package com.alquier.Equipos_Tecnologicos.repository;


import com.alquier.Equipos_Tecnologicos.model.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipoRepository extends JpaRepository<Equipo, Long> {}