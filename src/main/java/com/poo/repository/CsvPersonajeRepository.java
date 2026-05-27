package com.poo.repository;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import com.poo.exceptions.ArchivoPersonajeException;
import com.poo.model.Personaje;

public class CsvPersonajeRepository implements PersonajeRepository {

    private final String ruta;

    public CsvPersonajeRepository(String ruta) {
        this.ruta = ruta;
    }

    @Override
    public List<Personaje> getListaPersonajes() throws ArchivoPersonajeException {

        final List<Personaje> personajes = new ArrayList<>();

        try {
            final BufferedReader reader = new BufferedReader(new FileReader(ruta));
            String linea;
            reader.readLine();

            while ((linea = reader.readLine()) != null) {
                final String[] columnas = linea.split(",");
                final PersonajeData data = new PersonajeData(columnas[0], columnas[1]);
                final Personaje personaje = PersonajeFactory.crearDesdeData(data);
                personajes.add(personaje);
            }
            reader.close();

        } catch (Exception e) {
            throw new ArchivoPersonajeException("No se pudieron cargar los personajes desde CSV.", e);
        }
        return personajes;
    }

}
