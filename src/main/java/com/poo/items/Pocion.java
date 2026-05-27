package com.poo.items;

import com.poo.model.Personaje;

public class Pocion {

    private final String nombre;
    private final int cantidadCuracion;

    public Pocion(String nombre, int cantidadCuracion) {
        this.nombre = nombre;
        this.cantidadCuracion = cantidadCuracion;
    }

    public void usar(final Personaje personaje) {
        System.out.println(personaje.getNombre() + " uso " + nombre + ".");
        personaje.curarVida(cantidadCuracion);
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadCuracion() {
        return cantidadCuracion;
    }

}
