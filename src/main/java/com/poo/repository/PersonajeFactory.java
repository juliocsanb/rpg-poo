package com.poo.repository;

import com.poo.enums.TipoPersonaje;
import com.poo.model.Arquero;
import com.poo.model.Curandero;
import com.poo.model.Guerrero;
import com.poo.model.Mago;
import com.poo.model.Personaje;

public class PersonajeFactory {

    public static Personaje crearDesdeData(
            final PersonajeData data) {
        final TipoPersonaje tipo = TipoPersonaje.valueOf(data.getTipo());

        switch (tipo) {
            case GUERRERO:
                return new Guerrero(data.getNombre());
            case MAGO:
                return new Mago(data.getNombre());
            case ARQUERO:
                return new Arquero(data.getNombre());
            case CURANDERO:
                return new Curandero(data.getNombre());
            default:
                return new Mago("Alam");
        }
    }
}
