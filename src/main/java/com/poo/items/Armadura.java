package com.poo.items;

public class Armadura {

    private final String nombre;
    private final int defansaExtra;

    public Armadura(String nombre, int defansaExtra) {
        this.nombre = nombre;
        this.defansaExtra = defansaExtra;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDefansaExtra() {
        return defansaExtra;
    }

}
