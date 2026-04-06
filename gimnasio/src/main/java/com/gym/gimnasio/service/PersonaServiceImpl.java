package com.gym.gimnasio.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gym.gimnasio.models.Persona;
import com.gym.gimnasio.repository.PersonaRepository;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository repository;

    @Override
    public Persona guardar(Persona persona) {
        persona.setFechaAlta(LocalDateTime.now());
        persona.setHabilitado(true);
        return repository.save(persona);
    }

    @Override
    public List<Persona> listar() {
        return repository.findAll();
    }

    @Override
    public Persona buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        Persona persona = buscarPorId(id);
        if (persona != null) {
            persona.setHabilitado(false);
            persona.setFechaBaja(LocalDateTime.now());
            repository.save(persona);
        }
    }
}
