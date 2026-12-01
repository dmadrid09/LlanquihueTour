package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class ServicioTuristico {
    private String nombre;
    private double duracionHoras;

    public ServicioTuristico(){}

    public ServicioTuristico(String nombre,double duracionHoras) {
        Validador.exigirNumerosPositivos(duracionHoras,"duracion horas");
        this.duracionHoras = duracionHoras;
        this.nombre = Validador.exigirTextoNoVacio(nombre,"nombre");
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return " Duracion = " + duracionHoras +
                " Nombre del Tour = " + nombre;
    }
}

