package com.poo;

import java.util.ArrayList;
import java.util.List;

import com.poo.enums.TipoDanio;
import com.poo.exceptions.ArchivoPersonajeException;
import com.poo.interfaces.HabilidadEspecial;
import com.poo.items.Arma;
import com.poo.items.Armadura;
import com.poo.items.Pocion;
import com.poo.model.Arquero;
import com.poo.model.Curandero;
import com.poo.model.Guerrero;
import com.poo.model.Mago;
import com.poo.model.Personaje;
import com.poo.repository.CsvPersonajeRepository;
import com.poo.repository.JsonPersonajeRepository;
import com.poo.repository.PersonajeRepository;
import com.poo.service.Batalla;

public class Main {
    public static void main(String[] args) {
        // final PersonajeRepository repositoryCsv = new CsvPersonajeRepository("rpg/src/data/personajes.csv");
        // final List<Personaje> personajes = repositoryCsv.getListaPersonajes();

        final PersonajeRepository repositoryJson = new JsonPersonajeRepository("src/data/personajes.json");
        List<Personaje> personajes = new ArrayList<>();
        try {
            personajes = repositoryJson.getListaPersonajes();
        } catch (ArchivoPersonajeException e) {
            e.printStackTrace();
        }
        for (final Personaje personaje : personajes) {
            personaje.mostrarInformacion();
        }
        // final Guerrero solaire = new Guerrero("Solaire de Astora");
        // final Mago logan = new Mago("Big Hat Logan");
        // final Arquero pharis = new Arquero("Pharis");
        // final Curandero reah = new Curandero("Reah de Thorolund");

        // solaire.equiparArma(new Arma("Espada recta de Astora", 12,
        // TipoDanio.FISICO));
        // solaire.equiparArmadura(new Armadura("Armadura de Solaire", 8));

        // logan.equiparArma(new Arma("Catalizador de Logan", 14, TipoDanio.MAGICO));
        // logan.equiparArmadura(new Armadura("Sombrero grande", 4));

        // pharis.equiparArma(new Arma("Arco negro de Pharis", 13,
        // TipoDanio.DISTANCIA));
        // pharis.equiparArmadura(new Armadura("Armadura de cazador", 5));

        // reah.equiparArma(new Arma("Talisman de Thorolund", 9, TipoDanio.SAGRADO));
        // reah.equiparArmadura(new Armadura("Tunica sagrada", 5));

        // final List<Personaje> personajes = new ArrayList<>();

        // personajes.add(solaire);
        // personajes.add(logan);
        // personajes.add(pharis);
        // personajes.add(reah);

        // System.out.println("===== PERSONAJES =====");

        // for (final Personaje personaje : personajes) {
        // personaje.mostrarInformacion();
        // }

        // System.out.println();
        // System.out.println("===== ATAQUES CON POLIMORFISMO =====");

        // for (final Personaje personaje : personajes) {
        // personaje.atacar(logan);
        // }

        // System.out.println();
        // System.out.println("===== HABILIDADES ESPECIALES =====");

        // for (final Personaje personaje : personajes) {
        // if (personaje instanceof HabilidadEspecial) {
        // final HabilidadEspecial personajeConHabilidad = (HabilidadEspecial)
        // personaje;
        // personajeConHabilidad.usarHabilidadEspecial(logan);
        // }
        // }

        // System.out.println();
        // System.out.println("===== CURACION =====");

        // reah.curar(solaire);

        // System.out.println();
        // System.out.println("===== POCION =====");

        // final Pocion frascoEstus = new Pocion("Frasco de Estus", 40);
        // frascoEstus.usar(logan);

        // System.out.println();
        // System.out.println("===== BATALLA ALEATORIA =====");

        // final Guerrero artorias = new Guerrero("Artorias el Caminante del Abismo");
        // final Mago seath = new Mago("Seath el Descamado");

        // artorias.equiparArma(new Arma("Espadon de Artorias", 18, TipoDanio.FISICO));
        // artorias.equiparArmadura(new Armadura("Armadura de Artorias", 10));

        // seath.equiparArma(new Arma("Cristal primordial", 16, TipoDanio.MAGICO));
        // seath.equiparArmadura(new Armadura("Escamas de dragon", 7));

        // personajes.add(artorias);
        // personajes.add(seath);

        // Batalla.iniciarBatalla(artorias, seath);

        // System.out.println();
        // System.out.println("===== INFORMACION FINAL =====");

        // for (final Personaje personaje : personajes) {
        // personaje.mostrarInformacion();
        // }
    }
}