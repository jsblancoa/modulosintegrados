package com.tiendaPCI.login.services;

import com.tiendaPCI.login.model.Persona;
import java.util.List;
import java.util.Optional;

public interface PersonaService {
    Persona guardarPersona(Persona persona);
    List<Persona> listarPersonas();
    Optional<Persona> buscarPorId(Long id);
    void eliminarPersona(Long id);
    Optional<Persona> buscarPorCorreo(String correo);
}
