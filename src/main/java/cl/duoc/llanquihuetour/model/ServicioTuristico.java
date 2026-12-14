package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

// Clase abstracta para ServicioTuristico
public abstract class ServicioTuristico {
    private String nombre;
    private double duracionHoras;


    public ServicioTuristico(String nombre, double duracionHoras) {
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

    public abstract void mostrarInformacion();

    @Override
    public String toString() {
        return nombre + " | Duración: " + duracionHoras + " hrs";

    }
}
