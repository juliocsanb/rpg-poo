package com.poo.items;

import com.poo.enums.TipoDanio;

public final class Arma {
    
    private final String nombre;
    private final int danioExtra;
    private final TipoDanio tipoDanio;

    public Arma(String nombre, int danioExtra, TipoDanio tipoDanio) {
        this.nombre = nombre;
        this.danioExtra = danioExtra;
        this.tipoDanio = tipoDanio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDanioExtra() {
        return danioExtra;
    }

    public TipoDanio getTipoDanio() {
        return tipoDanio;
    }

    
}
