package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;


    public PaseoLacustre(String nombre, double duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        setTipoEmbarcacion(tipoEmbarcacion);
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = Validador.exigirTextoNoVacio(tipoEmbarcacion, "tipo de embarcación");
    }


    @Override
    public String toString() {
        return " Paseo Lacustre : " + super.toString() +
                " | Tipo de Embarcacion : " + tipoEmbarcacion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Paseo Lacustre: " + getNombre()
                + " | Duración: " + getDuracionHoras() + " hrs"
                + " | Tipo de Embarcación: " + tipoEmbarcacion);
    }
}
