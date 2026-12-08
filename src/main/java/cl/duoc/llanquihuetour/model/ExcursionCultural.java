package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;


    public ExcursionCultural(String nombre, double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        setLugarHistorico(lugarHistorico);
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = Validador.exigirTextoNoVacio(lugarHistorico, "lugar histórico");
    }

    @Override
    public String toString() {
        return " Excursion Cultural : " + super.toString() +
                " | Lugar Historico : " + lugarHistorico;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Excursión Cultural: " + getNombre()
                + " | Duración: " + getDuracionHoras() + " hrs"
                + " | Lugar Histórico: " + lugarHistorico);
    }
}
