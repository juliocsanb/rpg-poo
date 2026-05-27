package com.poo.model;

import com.poo.enums.TipoPersonaje;
import com.poo.interfaces.HabilidadEspecial;

public class Guerrero extends Personaje implements HabilidadEspecial {

    public Guerrero(final String nombre) {
        super(nombre, TipoPersonaje.GUERRERO, 160, 28, 12);
    }

    @Override
    public void usarHabilidadEspecial(Personaje objetivo) {
        System.out.println(getNombre() + " usa Golpe Brutal contra " + objetivo.getNombre() + ".");
        objetivo.recibirDanio(calcularAtaqueTotal() + 25);
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(getNombre() + " ataca con espada a " + enemigo.getNombre() + ".");
        enemigo.recibirDanio(calcularAtaqueTotal());
    }

}
