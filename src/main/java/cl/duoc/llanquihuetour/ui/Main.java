package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorDatos;
import cl.duoc.llanquihuetour.data.GestorServicios;
import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.ServicioTuristico;
import cl.duoc.llanquihuetour.service.GestorClientes;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Punto de entrada de consola para la aplicación LlanquihueTour.
 * <p>
 * Coordina la carga de clientes desde archivo, aplica el filtro de nacionalidad
 * mediante la capa de servicio y muestra por consola los clientes y los servicios
 * turísticos disponibles, manejando posibles errores de lectura de archivos.
 * </p>
 *
 */
public class Main {


    public static void main(String[] args) {
        // 1. Carga y gestión de clientes desde archivo
        Path ruta = Path.of("src", "main", "resources", "clientes.txt");
        GestorDatos gestorDatos = new GestorDatos();

        try {
            List<Cliente> listaClientes = gestorDatos.cargarLista(ruta);
            System.out.println("Número de clientes agendados: " + listaClientes.size());

            System.out.println("\n===== Lista de clientes =====");
            for (Cliente cliente : listaClientes) {
                System.out.println(cliente);
            }

            GestorClientes gestorClientes = new GestorClientes();
            List<Cliente> clientesChilenos = gestorClientes.filtrarChilenos(listaClientes);

            System.out.println("\n===== Clientes con nacionalidad chilena =====");
            if (clientesChilenos.isEmpty()) {
                System.out.println("No se encontraron clientes con nacionalidad chilena.");
            } else {
                for (Cliente cliente : clientesChilenos) {
                    System.out.println(cliente);
                }
                System.out.println("Total de clientes con nacionalidad chilena N°: " + clientesChilenos.size());
            }

        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo: ");
            System.err.println(e.getMessage());
        }

        //Aca cargamos los tours
        GestorServicios gestorServicios = new GestorServicios();
        List<ServicioTuristico> servicios = gestorServicios.crearServicios();

        System.out.println("\n===== Lista de tours disponibles =====");
        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }
    }
}