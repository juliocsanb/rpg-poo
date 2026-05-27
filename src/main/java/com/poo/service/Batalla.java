package com.poo.service;

import java.util.Random;

import com.poo.interfaces.HabilidadEspecial;
import com.poo.model.Personaje;

public class Batalla {

    private static final int EXPERIENCIA_POR_VICTORIA = 120;
    private static final int MAXIMO_TURNOS = 20;
    private static final double PROBABILIDAD_HABILIDAD_ESPECIAL = 0.35;

    private static final Random RANDOM = new Random();

    private Batalla() {
    }

    public static Personaje iniciarBatalla(final Personaje personaje1, final Personaje personaje2) {
        System.out.println();
        System.out.println("===== BATALLA =====");
        System.out.println(personaje1.getNombre() + " VS " + personaje2.getNombre());

        int turno = 1;

        while (personaje1.estaVivo() && personaje2.estaVivo() && turno <= MAXIMO_TURNOS) {
            System.out.println();
            System.out.println("Turno " + turno);

            if (RANDOM.nextBoolean()) {
                ejecutarTurno(personaje1, personaje2);
                if (personaje2.estaVivo()) {
                    ejecutarTurno(personaje2, personaje1);
                }
            } else {
                ejecutarTurno(personaje2, personaje1);
                if (personaje1.estaVivo()) {
                    ejecutarTurno(personaje1, personaje2);
                }
            }

            mostrarEstado(personaje1, personaje2);
            turno++;
        }

        final Personaje ganador = obtenerGanador(personaje1, personaje2);

        System.out.println();
        System.out.println("Ganador: " + ganador.getNombre());

        ganador.ganarExperiencia(EXPERIENCIA_POR_VICTORIA);

        return ganador;
    }

    private static void ejecutarTurno(final Personaje atacante, final Personaje defensor) {
        if (atacante instanceof HabilidadEspecial && RANDOM.nextDouble() < PROBABILIDAD_HABILIDAD_ESPECIAL) {
            final HabilidadEspecial personajeConHabilidad = (HabilidadEspecial) atacante;
            personajeConHabilidad.usarHabilidadEspecial(defensor);
        } else {
            atacante.atacar(defensor);
        }
    }

    private static Personaje obtenerGanador(final Personaje personaje1, final Personaje personaje2) {
        if (personaje1.estaVivo() && !personaje2.estaVivo()) {
            return personaje1;
        }

        if (personaje2.estaVivo() && !personaje1.estaVivo()) {
            return personaje2;
        }

        if (personaje1.getVidaActual() >= personaje2.getVidaActual()) {
            return personaje1;
        }

        return personaje2;
    }

    private static void mostrarEstado(final Personaje personaje1, final Personaje personaje2) {
        System.out.println();
        System.out.println("Estado actual:");
        System.out
                .println(personaje1.getNombre() + ": " + personaje1.getVidaActual() + "/" + personaje1.getVidaMaxima());
        System.out
                .println(personaje2.getNombre() + ": " + personaje2.getVidaActual() + "/" + personaje2.getVidaMaxima());
    }
}
