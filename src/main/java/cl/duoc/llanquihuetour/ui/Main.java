package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorDatos;
import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.data.GestorServicios;
import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.ColaboradorExterno;
import cl.duoc.llanquihuetour.model.Direccion;
import cl.duoc.llanquihuetour.model.GuiaTuristico;
import cl.duoc.llanquihuetour.model.ServicioTuristico;
import cl.duoc.llanquihuetour.model.Vehiculo;
import cl.duoc.llanquihuetour.service.GestorClientes;

import javax.swing.SwingUtilities;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Punto de entrada de la aplicación LlanquihueTour.
 * <p>
 * Coordina la carga de clientes desde archivo, muestra los servicios turísticos
 * disponibles, registra las entidades iniciales mediante la interfaz Registrable
 * e inicia la interfaz gráfica principal (VentanaPrincipal).
 * </p>
 */
public class Main {

    public static void main(String[] args) {
        // Cargamos los clientes desde un archivo .txt para mostrar por consola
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
            System.err.println("No se pudo leer el archivo:");
            System.err.println(e.getMessage());
        }

        //Aca instanciamos el gestor de entidades
        GestorEntidades gestorEntidades = new GestorEntidades();

        // Instanciamos los guias turisticos uno senior y otro estandar
        gestorEntidades.agregarEntidad(new GuiaTuristico(
                "Camila Soto",
                "+56981112222",
                new Direccion("Av. Vicente Pérez Rosales", "450", "Puerto Varas"),
                "17.456.789-3",
                "Inglés / Portugués",
                7
        ));
        gestorEntidades.agregarEntidad(new GuiaTuristico(
                "Matías Herrera",
                "+56982223333",
                new Direccion("San Bernardo", "210", "Frutillar"),
                "19.321.654-8",
                "Inglés",
                2
        ));

        // Instanciamos Vehículos uno de flota grande y otro estandar
        gestorEntidades.agregarEntidad(new Vehiculo(
                "PJRK-42",
                "Mercedes-Benz Sprinter",
                18
        ));
        gestorEntidades.agregarEntidad(new Vehiculo(
                "LKTW-89",
                "Hyundai H1",
                8
        ));

        //Colaboradores externos (dos empresas y rubros distintos)
        gestorEntidades.agregarEntidad(new ColaboradorExterno(
                "Andrea Paredes",
                "+56974445555",
                new Direccion("Costanera", "1020", "Llanquihue"),
                "15.987.321-2",
                "Catamaranes del Lago SpA",
                "Navegación Lacustre"
        ));
        gestorEntidades.agregarEntidad(new ColaboradorExterno(
                "Roberto Muñoz",
                "+56975556666",
                new Direccion("Santa Rosa", "340", "Puerto Varas"),
                "16.543.210-K",
                "Fotografía Austral Ltda.",
                "Fotografía Turística"
        ));

        System.out.println("\n===== Reporte de entidades registradas =====");
        System.out.println(gestorEntidades.generarReporte());

        Direccion direccionBase = new Direccion("Av. Costanera", "100", "Puerto Varas");

        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal(gestorEntidades);
            ventana.setVisible(true);
        });

    }
}