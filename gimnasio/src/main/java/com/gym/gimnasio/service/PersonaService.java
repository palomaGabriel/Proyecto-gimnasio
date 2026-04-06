package com.gym.gimnasio.service;

import java.util.List;
import com.gym.gimnasio.models.Persona;

public interface PersonaService {

    Persona guardar(Persona persona);

    List<Persona> listar();

    Persona buscarPorId(Integer id);

    void eliminar(Integer id);

}