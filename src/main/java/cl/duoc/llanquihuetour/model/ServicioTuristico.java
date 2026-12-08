package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class ServicioTuristico {
    private String nombre;
    private double duracionHoras;


    public ServicioTuristico(String nombre, double duracionHoras) {
        Validador.exigirNumerosPositivos(duracionHoras, "duracion horas");
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        Validador.exigirNumerosPositivos(duracionHoras, "duración horas");
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = Validador.exigirTextoNoVacio(nombre, "nombre");
    }

    @Override
    public String toString() {
        return " Duracion : " + duracionHoras +
                " Nombre del Tour : " + nombre;
    }

    public void mostrarInformacion() {
        System.out.println("Servicio Turístico: " + nombre + " | Duración: " + duracionHoras + " hrs");
    }

}

