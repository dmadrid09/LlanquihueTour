package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class RutaGastronomica extends ServicioTuristico {
    private int numeroParadas;

    public RutaGastronomica(String saboresDelSur, int i) {
    }

    public RutaGastronomica(String nombre,double duracionHoras, int numeroParadas) {
        super(nombre, duracionHoras);
        Validador.exigirNumerosPositivos(numeroParadas,"numero de paradas");
        this.numeroParadas = numeroParadas;
    }

    public int getNumeroParadas() {
        return numeroParadas;
    }

    public void setNumeroParadas(int numeroParadas) {
        this.numeroParadas = numeroParadas;
    }

    @Override
    public String toString() {
        return " Ruta Gastronomica " + super.toString() +
                " | Numero de Paradas " + numeroParadas;
    }
}
