package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class ExcursionCultural extends ServicioTuristico{
    private String lugarHistorico;

    public ExcursionCultural() {}

    public ExcursionCultural(String nombre,double duracionHoras , String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = Validador.exigirTextoNoVacio(lugarHistorico,"lugar historico");
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public String toString() {
        return " Excursion Cultural " + super.toString() +
                " | Lugar Historico " + lugarHistorico;
    }
}
