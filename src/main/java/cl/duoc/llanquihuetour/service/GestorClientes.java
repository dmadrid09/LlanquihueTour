package cl.duoc.llanquihuetour.service;

import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.util.Validador;

import java.util.ArrayList;

public class GestorClientes {

    public void mostrarTodos(ArrayList<Cliente> listaClientes) {
        //Imprime todos los clientes
        for (Cliente cliente : listaClientes) {
            System.out.println(cliente);
        }
    }

    public void filtrarChilenos(ArrayList<Cliente> listaClientes) {
        //Filtro de nacionalidad
        System.out.println("=== Clientes con Nacionalidad Chilena ===");
        boolean hayChilenos = false;
        int contador = 0;

        for (Cliente clienteActual : listaClientes) {
            if (Validador.esTextoValido(clienteActual.getNacionalidad())
                    && (clienteActual.getNacionalidad().equalsIgnoreCase("Chileno")
                    || clienteActual.getNacionalidad().equalsIgnoreCase("Chilena"))) {
                System.out.println(clienteActual);
                hayChilenos = true;
                contador++;
            }
        }

        //Verificación si el filtro no encontró a nadie
        if (hayChilenos) {
            System.out.println("Total de clientes con nacionalidad chilena N°: " + contador);
        } else {
            System.out.println("No se encontraron clientes con nacionalidad chilena");
        }
    }
}