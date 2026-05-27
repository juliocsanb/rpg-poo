package com.poo.model;

import com.poo.enums.TipoPersonaje;
import com.poo.items.Arma;
import com.poo.items.Armadura;

public abstract class Personaje {

    private static final int EXPERIENCIA_POR_NIVEL = 100;
    private static final double PROBABILIDAD_CRITICO = 0.20;
    private static final double PROBABILIDAD_ESQUIVAR = 0.15;

    private final String nombre;
    private final TipoPersonaje tipoPersonaje;

    private int vidaMaxima;
    private int vidaActual;
    private int ataque;
    private int defensa;
    private int nivel;
    private int experiencia;

    private Arma arma;
    private Armadura armadura;

    public Personaje(
            final String nombre,
            final TipoPersonaje tipoPersonaje,
            final int vidaMaxima,
            final int ataque,
            final int defensa) {
        this.nombre = nombre;
        this.tipoPersonaje = tipoPersonaje;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.ataque = ataque;
        this.defensa = defensa;
        this.nivel = 1;
        this.experiencia = 0;
    }

    public abstract void atacar(Personaje enemigo);

    public void recibirDanio(final int danio) {
        final int defensaTotal = calcularDefensaTotal();
        int danioFinal = danio - defensaTotal;

        if (danioFinal < 1) {
            danioFinal = 1;
        }

        if (Math.random() < PROBABILIDAD_ESQUIVAR) {
            System.out.println(nombre + " esquivo el ataque.");
            return;
        }

        vidaActual -= danioFinal;

        if (vidaActual < 0) {
            vidaActual = 0;
        }

        System.out.print(nombre + " recibido " + danioFinal + " de danio.");
    }

    public void curarVida(final int cantidad) {
        if (!estaVivo()) {
            System.out.println(nombre + " no puede ser curado porque esta derrotado.");
            return;
        }

        vidaActual += cantidad;

        if (vidaActual > vidaMaxima) {
            vidaActual = vidaMaxima;
        }

        System.out.println(nombre + " recupero " + cantidad + " puntos de vida.");
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    public void ganarExperiencia(final int cantidad) {
        experiencia += cantidad;
        System.out.println(nombre + " gano " + cantidad + " punto de experiencia.");

        while (experiencia >= EXPERIENCIA_POR_NIVEL) {
            experiencia -= EXPERIENCIA_POR_NIVEL;
            subirNivel();
        }
    }

    private void subirNivel() {
        nivel++;
        vidaMaxima += 20;
        ataque += 5;
        defensa += 2;
        vidaActual = vidaMaxima;

        System.out.println(nombre + " subio al nivel " + nivel + ".");
    }

    public int calcularAtaqueTotal() {
        int ataqueTotal = ataque;
        if (arma != null) {
            ataqueTotal += arma.getDanioExtra();
        }

        if (Math.random() < PROBABILIDAD_CRITICO) {
            ataqueTotal *= 2;
            System.out.print(nombre + " hizo un golpe crítico.");
        }

        return ataqueTotal;
    }

    public int calcularDefensaTotal() {
        int defensaTotal = defensa;

        if (armadura != null) {
            defensaTotal += armadura.getDefansaExtra();
        }

        return defensaTotal;
    }

    public void mostrarInformacion() {
        System.out.println("--------------------------------");
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipoPersonaje);
        System.out.println("Vida: " + vidaActual + "/" + vidaMaxima);
        System.out.println("Ataque: " + ataque);
        System.out.println("Defensa: " + defensa);
        System.out.println("Defensa total: " + calcularDefensaTotal());
        System.out.println("Nivel: " + nivel);
        System.out.println("Experiencia: " + experiencia);

        if (arma != null) {
            System.out.println("Arma: " + arma.getNombre());
            System.out.println("Tipo de danio: " + arma.getTipoDanio());
        } else {
            System.out.println("Arma: Ninguna");
        }

        if (armadura != null) {
            System.out.println("Armadura: " + armadura.getNombre());
        } else {
            System.out.println("Armadura: Ninguna");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public TipoPersonaje getTipoPersonaje() {
        return tipoPersonaje;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public int getNivel() {
        return nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public Arma getArma() {
        return arma;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public void equiparArma(final Arma arma) {
        this.arma = arma;
    }

    public void equiparArmadura(final Armadura armadura) {
        this.armadura = armadura;
    }
}
