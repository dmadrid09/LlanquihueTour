package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

// Clase cliente con herencia de la clase persona
public class Cliente extends Persona {
    private String nacionalidad;
    private String idioma;


    public Cliente() {
        super();
    }

    public Cliente(String nombre, String telefono, Direccion direccion, String rut,
                   String nacionalidad, String idioma) {
        super(nombre, telefono, direccion, rut);
        this.nacionalidad = Validador.exigirTextoNoVacio(nacionalidad, "nacionalidad");
        this.idioma = Validador.exigirTextoNoVacio(idioma, "idioma");
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        return "DATOS DEL CLIENTE\n" +
                "-----------------\n" +
                "Nombre       : " + getNombre() + "\n" +
                "RUT          : " + getRut() + "\n" +
                "Teléfono     : " + getTelefono() + "\n" +
                "Dirección    : " + getDireccion().toString() + "\n" +
                "Nacionalidad : " + nacionalidad + "\n" +
                "Idioma       : " + idioma + "\n";

    }
}
