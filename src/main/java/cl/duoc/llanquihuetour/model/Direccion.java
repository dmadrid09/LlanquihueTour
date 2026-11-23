package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

//Clase direccion para composicion de la clase persona
public class Direccion {
    private String calle;
    private String numero;
    private String comuna;

    public Direccion() {
    }

    public Direccion(String calle, String numero, String comuna) {
        this.calle = Validador.exigirTextoNoVacio(calle, "calle");
        this.numero = Validador.exigirTextoNoVacio(numero, "número");
        this.comuna = Validador.exigirTextoNoVacio(comuna, "comuna");
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Direccion = " +
                "calle = " + calle + '\'' +
                ", numero = " + numero + '\'' +
                ", Comuna = " + comuna + '\'';
    }
}

