package com.poo.repository;

import java.util.List;

import com.poo.exceptions.ArchivoPersonajeException;
import com.poo.model.Personaje;

public interface PersonajeRepository {
    List<Personaje> getListaPersonajes() throws ArchivoPersonajeException;
}
