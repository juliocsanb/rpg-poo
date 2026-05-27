package com.poo.repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.poo.exceptions.ArchivoPersonajeException;
import com.poo.model.Personaje;
import java.io.File;

public class JsonPersonajeRepository implements PersonajeRepository {

    private final String ruta;

    public JsonPersonajeRepository(final String ruta){
        this.ruta = ruta;
    }

    @Override
    public List<Personaje> getListaPersonajes() throws ArchivoPersonajeException {
        final List<Personaje> personajes = new ArrayList<>();
        try{
            final ObjectMapper mapper = new ObjectMapper();

            final PersonajeData[] datos = mapper.readValue(new File(ruta), PersonajeData[].class);

            final List<PersonajeData> listaDatos = Arrays.asList(datos);

            for(PersonajeData data: listaDatos){
                final Personaje personaje = PersonajeFactory.crearDesdeData(data);
                personajes.add(personaje);
            }
        }catch(Exception e){
            throw new ArchivoPersonajeException("No se pudieron cargar los personajes desde CSV.", e);
        }

        return personajes;
    }
    
}
