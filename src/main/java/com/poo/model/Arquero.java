package com.poo.model;

import com.poo.enums.TipoPersonaje;
import com.poo.interfaces.HabilidadEspecial;

public final class Arquero extends Personaje implements HabilidadEspecial {
    
    private static final int FLECHAS_LLUVIAS_DE_FLECHAS = 3;

    private int flechas;

    public Arquero(final String nombre) {
        super(nombre, TipoPersonaje.ARQUERO, 125, 26, 8);
        this.flechas = 15;
    }

    @Override
    public void atacar(final Personaje enemigo) {
        if (flechas > 0) {
            System.out.println(getNombre() + " dispara una flecha a " + enemigo.getNombre() + ".");
            enemigo.recibirDanio(calcularAtaqueTotal());
            flechas--;
        } else {
            System.out.println(getNombre() + " no tiene flechas y golpea con el arco.");
            enemigo.recibirDanio(8);
        }
    }

    @Override
    public void usarHabilidadEspecial(final Personaje objetivo) {
        if (flechas >= FLECHAS_LLUVIAS_DE_FLECHAS) {
            System.out.println(getNombre() + " usa Lluvia de Flechas contra " + objetivo.getNombre() + ".");
            objetivo.recibirDanio(calcularAtaqueTotal() + 30);
            flechas -= FLECHAS_LLUVIAS_DE_FLECHAS;
        } else {
            System.out.println(getNombre() + " no tiene suficientes flechas.");
        }
    }

    public int getFlechas() {
        return flechas;
    }
}
