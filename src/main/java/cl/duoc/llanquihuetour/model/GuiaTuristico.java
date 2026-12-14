package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class GuiaTuristico extends Persona implements Registrable {
    private String idiomasDisponibles;
    private int anosExperiencia;

    public GuiaTuristico(String nombre, String telefono, Direccion direccion, String rut,
                         String idiomasDisponibles, int anosExperiencia) {
        super(nombre, telefono, direccion, rut);
        setIdiomasDisponibles(idiomasDisponibles);
        setAnosExperiencia(anosExperiencia);
    }

    public String getIdiomasDisponibles() {
        return idiomasDisponibles;
    }

    public void setIdiomasDisponibles(String idiomasDisponibles) {
        this.idiomasDisponibles = Validador.exigirTextoNoVacio(idiomasDisponibles, "idioma de especialidad");
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        if (anosExperiencia < 0) {
            throw new IllegalArgumentException("El campo 'años de experiencia' no puede ser negativo.");
        }
        this.anosExperiencia = anosExperiencia;
    }

    @Override
    public String mostrarResumen() {
        return "[GUÍA TURÍSTICO] " + getNombre() + "  (RUT: " + getRut() + ")\n"
                + "  Tel: " + getTelefono() + " | Idiomas: " + idiomasDisponibles
                + " | Experiencia: " + anosExperiencia + " años\n"
                + "  Dirección: " + getDireccion();
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
