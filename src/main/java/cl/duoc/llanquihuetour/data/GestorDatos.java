package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.Direccion;
import cl.duoc.llanquihuetour.util.Validador;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class GestorDatos {

    public ArrayList<Cliente> cargarLista(Path ruta) throws IOException {
        ArrayList<Cliente> listaClientes = new ArrayList();

        try (BufferedReader lector = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
            String linea;
            int contador = 0;

            while ((linea = lector.readLine()) != null) {
                contador++;
                if (!Validador.esTextoValido(linea)) {
                    continue;
                }
                String[] campos = linea.split(";", -1);
                if (!Validador.tieneCantidadCampos(campos, 8)) {
                    System.out.println("Cliente con falta de datos - número línea: " + contador);
                    continue;
                }
                try {
                    String nombre = campos[0].trim();
                    String rut = campos[1].trim();
                    String telefono = campos[2].trim();
                    String calle = campos[3].trim();
                    String numero = campos[4].trim();
                    String comuna = campos[5].trim();
                    String nacionalidad = campos[6].trim();
                    String idioma = campos[7].trim();

                    Direccion direccion = new Direccion(calle, numero, comuna);
                    Cliente cliente = new Cliente(nombre, telefono, direccion, rut, nacionalidad, idioma);

                    listaClientes.add(cliente);

                } catch (IllegalArgumentException e) {
                    System.err.println(" No se llenaron todos los datos " + "linea faltante " + contador + e.getMessage());

                }


            }


        }
        return listaClientes;
    }
}