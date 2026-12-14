package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class Vehiculo implements Registrable {
    private String patente;
    private String modelo;
    private int capacidadPasajeros;

    public Vehiculo(String patente, String modelo, int capacidadPasajeros) {
        setPatente(patente);
        setModelo(modelo);
        setCapacidadPasajeros(capacidadPasajeros);
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = Validador.exigirTextoNoVacio(patente, "patente").toUpperCase();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = Validador.exigirTextoNoVacio(modelo, "modelo");
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        Validador.exigirNumerosPositivos(capacidadPasajeros, "capacidad de pasajeros");
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] " + modelo + "\n" // usa tus atributos reales (ej. marca + " " + modelo)
                + "  Patente: " + patente + " | Capacidad: " + capacidadPasajeros + " pasajeros";
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
