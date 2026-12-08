package cl.duoc.llanquihuetour.util;

public class Validador {

    //coinstructor privado para evitar que se instancie
    private Validador() {
    }

    // aca el metodo devuelve true si el texto existe
    public static boolean esTextoValido(String texto) {
        return texto != null && !texto.isBlank();
    }

    //este metodo exige que el campo no este vacio, sino lanza una excepcion
    public static String exigirTextoNoVacio(String texto, String nombreCampo) {
        if (!esTextoValido(texto)) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' no puede estar vacío.");
        }
        return texto.trim();
    }

    //metodo para verificar que se tengan los campos  esperadas
    public static boolean tieneCantidadCampos(String[] campos, int cantidadEsperada) {
        return campos != null && campos.length == cantidadEsperada;
    }

    //metodo para verificar que sean numeros positivos
    public static void exigirNumerosPositivos(double valor, String nombreCampo) {
        if (valor <= 0) {
            throw new IllegalArgumentException("el campo" + nombreCampo + "debe ser mayor a 0"
            );
        }
    }
}