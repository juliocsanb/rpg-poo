package com.poo.model;

import com.poo.enums.TipoPersonaje;
import com.poo.interfaces.Curable;

public final class Curandero extends Personaje implements Curable {

    private static final int CURACION_BASE = 35;

    public Curandero(final String nombre) {
        super(nombre, TipoPersonaje.CURANDERO, 130, 15, 7);
    }

    @Override
    public void atacar(final Personaje enemigo) {
        System.out.println(getNombre() + " golpea con su baston a " + enemigo.getNombre() + ".");
        enemigo.recibirDanio(calcularAtaqueTotal());
    }

    @Override
    public void curar(final Personaje aliado) {
        System.out.println(getNombre() + " cura a " + aliado.getNombre() + ".");
        aliado.curarVida(CURACION_BASE);
    }
}
