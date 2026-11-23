package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorDatos;
import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.service.GestorClientes;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Sistema LLanquihue tour para colaboraores y clientes:
 * <p> Primero Configuramos la ruta del archivo en eñ path</p>
 * <p> Segundo LLamamos a la clase gestor dato con su metodo para cargar la lista </p>
 * <p> tercero imprimimos   </p>
 * <p> Tambien se manejan excepciones </p>
 */


public class Main {

    public static void main(String[] args) {
        //Ruta para el archivo
        Path ruta = Path.of("src", "main", "resources", "clientes.txt");
        GestorDatos gestor = new GestorDatos();
        //Cargamos la lista
        try {
            ArrayList<Cliente> listaClientes = gestor.cargarLista(ruta);
            System.out.println("Numero de Clientes Agendados :" + listaClientes.size());


            GestorClientes servicio = new GestorClientes();
            servicio.mostrarTodos(listaClientes);
            servicio.filtrarChilenos(listaClientes);

        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo " + ruta.toAbsolutePath());
            System.err.println(e.getMessage());
        }


    }


}

