package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

//Clase Persona, composicion con la clase direccion y la clase cliente va a heredar esta clase perosna
public class Persona {
    private String nombre;
    private String rut;
    private String telefono;
    private Direccion direccion;

    public Persona() {
    }

    public Persona(String nombre, String telefono, Direccion direccion, String rut) {
        setNombre(nombre);
        setTelefono(telefono);
        setDireccion(direccion);
        setRut(rut);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = Validador.exigirTextoNoVacio(nombre, "nombre");
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        if (direccion == null) {
            throw new IllegalArgumentException("La dirección no puede ser nula.");
        }
        this.direccion = direccion;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = Validador.exigirTextoNoVacio(rut, "RUT");
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = Validador.exigirTextoNoVacio(telefono, "teléfono");
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", rut='" + rut + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion=" + direccion +
                '}';
    }
}
