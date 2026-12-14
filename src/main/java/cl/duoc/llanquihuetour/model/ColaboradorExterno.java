package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.util.Validador;

public class ColaboradorExterno extends Persona implements Registrable {
    private String empresa;
    private String rubroServicio;

    public ColaboradorExterno(String nombre, String telefono, Direccion direccion, String rut,
                              String empresa, String rubroServicio) {
        super(nombre, telefono, direccion, rut);
        setEmpresa(empresa);
        setRubroServicio(rubroServicio);
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = Validador.exigirTextoNoVacio(empresa, "empresa");
    }

    public String getRubroServicio() {
        return rubroServicio;
    }

    public void setRubroServicio(String rubroServicio) {
        this.rubroServicio = Validador.exigirTextoNoVacio(rubroServicio, "rubro de servicio");
    }

    @Override
    public String mostrarResumen() {
        return "[COLABORADOR EXTERNO] " + getNombre() + "  (RUT: " + getRut() + ")\n"
                + "  Tel: " + getTelefono() + " | Empresa: " + empresa + " | Rubro: " + rubroServicio + "\n"
                + "  Dirección: " + getDireccion();
    }
    @Override
    public String toString() {
        return mostrarResumen();
    }
}