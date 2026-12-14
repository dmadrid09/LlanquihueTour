package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class GuiaTuristico extends Persona implements Registrable {
    private String idiomasDisponibles;
    private int anosExperiencia;

    public GuiaTuristico(String nombre, String telefono, Direccion direccion, String rut,
                         String idiomasDisponibles, int aniosExperiencia) {
        super(nombre, telefono, direccion, rut);
        setIdiomasDisponibles(idiomasDisponibles); // <-- Pasa el parámetro, NO this.idiomasDisponibles
        setAniosExperiencia(aniosExperiencia);
    }

    public String getidiomasDisponibles() {
        return idiomasDisponibles;
    }

    public void setIdiomasDisponibles(String idiomasDisponibles) {
        this.idiomasDisponibles = Validador.exigirTextoNoVacio(idiomasDisponibles, "idioma de especialidad");
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        if (aniosExperiencia < 0) {
            throw new IllegalArgumentException("El campo 'años de experiencia' no puede ser negativo.");
        }
        this.anosExperiencia = aniosExperiencia;
    }

    @Override
    public String mostrarResumen() {
        return "[GUÍA TURÍSTICO] " + getNombre()
                + " | RUT: " + getRut()
                + " | Tel: " + getTelefono()
                + " | Especialidad: " + idiomasDisponibles
                + " | Experiencia: " + anosExperiencia + " años";
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
