package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class RutaGastronomica extends ServicioTuristico {
    private int numeroParadas;

    public RutaGastronomica(String nombre, double duracionHoras, int numeroParadas) {
        super(nombre, duracionHoras);
        setNumeroParadas(numeroParadas);
    }

    public int getNumeroParadas() {
        return numeroParadas;
    }

    public void setNumeroParadas(int numeroParadas) {
        Validador.exigirNumerosPositivos(numeroParadas, "número de paradas");
        this.numeroParadas = numeroParadas;
    }


    @Override
    public String toString() {
        return " Ruta Gastronomica " + super.toString() +
                " | Numero de Paradas : " + numeroParadas;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Ruta Gastronómica: " + getNombre()
                + " | Duración: " + getDuracionHoras() + " hrs"
                + " | Número de Paradas: " + numeroParadas);
    }
}
