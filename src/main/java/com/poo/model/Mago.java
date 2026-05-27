package com.poo.model;

import com.poo.enums.TipoPersonaje;
import com.poo.interfaces.HabilidadEspecial;

public final class Mago extends Personaje implements HabilidadEspecial {

    private static final int COSTO_BOLA_DE_FUEGO = 30;
    private int mana;

    public Mago(final String nombre) {
        super(nombre, TipoPersonaje.MAGO, 110, 35, 5);
        this.mana = 100;
    }

    @Override
    public void usarHabilidadEspecial(Personaje objetivo) {
        if (mana >= COSTO_BOLA_DE_FUEGO) {
            System.out.println(getNombre() + " usa Bola de Fuego contra " + objetivo.getNombre() + ".");
            objetivo.recibirDanio(calcularAtaqueTotal() + 35);
            mana -= COSTO_BOLA_DE_FUEGO;
        } else {
            System.out.println(getNombre() + " no tiene suficiente mana.");
        }
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(getNombre() + " lanza un hechizo a " + enemigo.getNombre() + ".");
        enemigo.recibirDanio(calcularAtaqueTotal());
    }

    public int getMana() {
        return mana;
    }
}
