package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.ExcursionCultural;
import cl.duoc.llanquihuetour.model.PaseoLacustre;
import cl.duoc.llanquihuetour.model.RutaGastronomica;
import cl.duoc.llanquihuetour.model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    public List<ServicioTuristico> crearServicios() {

        List<ServicioTuristico> servicios = new ArrayList<>();

        servicios.add(new RutaGastronomica("Sabores del sur", 4, 2));
        servicios.add(new RutaGastronomica("La ruta del kuchen", 6, 1));

        servicios.add(new ExcursionCultural("City tour por Llanquihue", 3, "Lago Llanquihue"));
        servicios.add(new ExcursionCultural("City tour Frutillar", 6, "Catedral de Frutillar"));

        servicios.add(new PaseoLacustre("Fiesta en barco", 10, "Barco Catamaran"));
        servicios.add(new PaseoLacustre("Tour Lago todos los santos", 8, "Lancha Rapida"));

        return servicios;
    }
}
