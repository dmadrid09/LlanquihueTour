package cl.duoc.llanquihuetour.service;

import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.util.Validador;

import java.util.ArrayList;
import java.util.List;

public class GestorClientes {

    public List<Cliente> filtrarChilenos(List<Cliente> listaClientes) {
        List<Cliente> chilenos = new ArrayList<>();

        if (listaClientes == null) {
            return chilenos;
        }

        for (Cliente clienteActual : listaClientes) {
            if (clienteActual != null
                    && Validador.esTextoValido(clienteActual.getNacionalidad())
                    && (clienteActual.getNacionalidad().equalsIgnoreCase("Chileno")
                    || clienteActual.getNacionalidad().equalsIgnoreCase("Chilena"))) {
                chilenos.add(clienteActual);
            }
        }

        return chilenos;
    }
}