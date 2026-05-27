package com.poo.repository;

public class PersonajeData {
    private String tipo;
    private String nombre;

    public PersonajeData(){}

    public PersonajeData(String tipo, String nombre) {
        this.tipo = tipo;
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

}
