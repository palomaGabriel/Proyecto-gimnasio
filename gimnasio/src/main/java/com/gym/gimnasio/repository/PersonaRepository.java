package com.gym.gimnasio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gym.gimnasio.models.Persona;
import java.util.Optional;

public interface PersonaRepository extends JpaRepository<Persona, Integer> {
    //buscar persona por correo
    Optional<Persona> findByCorreo(String correo);

}