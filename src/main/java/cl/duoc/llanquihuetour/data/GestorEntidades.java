package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.ColaboradorExterno;
import cl.duoc.llanquihuetour.model.GuiaTuristico;
import cl.duoc.llanquihuetour.model.Registrable;
import cl.duoc.llanquihuetour.model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona la colección de entidades que implementan Registrable
 * y aplica lógica diferenciada según el tipo real usando instanceof.
 */
public class GestorEntidades {
    private final List<Registrable> entidades = new ArrayList<>();

    public void agregarEntidad(Registrable entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("La entidad a registrar no puede ser nula.");
        }
        entidades.add(entidad);
    }

    public List<Registrable> obtenerEntidades() {
        return entidades;
    }

    public String generarResumen() {
        if (entidades.isEmpty()) {
            return "No hay entidades registradas en el sistema.";
        }

        StringBuilder sb = new StringBuilder();
        for (Registrable entidad : entidades) {
            sb.append(entidad.mostrarResumen()).append("\n---------------------------------------------------------\n");
        }
        return sb.toString();
    }

    public String generarReporte() {
        if (entidades.isEmpty()) {
            return "No hay entidades registradas para clasificar.";
        }

        StringBuilder sb = new StringBuilder();

        for (Registrable entidad : entidades) {
            String accion;

            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                if (guia.getAnosExperiencia() >= 5) {
                    accion = "Guía Senior";
                } else {
                    accion = "Guía Estándar";
                }
            } else if (entidad instanceof Vehiculo) {

                Vehiculo vehiculo = (Vehiculo) entidad;
                if (vehiculo.getCapacidadPasajeros() >= 15) {
                    accion = "Flota grande, Patente: " + vehiculo.getPatente() + ").";
                } else {
                    accion = "Flota estándar, Patente: " + vehiculo.getPatente() + ").";
                }
            } else if (entidad instanceof ColaboradorExterno) {

                ColaboradorExterno colaborador = (ColaboradorExterno) entidad;
                accion = "Coordinar servicio de " + colaborador.getRubroServicio()
                        + " con " + colaborador.getEmpresa() + ".";
            } else {
                accion = "Entidad sin acción específica definida.";
            }

            sb.append(entidad.mostrarResumen()).append("\n");
            sb.append("-> ").append(accion).append("\n");
            sb.append("---------------------------------------------------------\n");
        }
        return sb.toString();
    }
}