package zonaGeografica;

public class ZonaGeografica {

    public String calcularRuta(String ubicacion) {
        if (ubicacion == null || ubicacion.trim().isEmpty()) {
            return "Ruta no definida";
        }
        return "Dirigirse a zona: " + ubicacion;
    }
}
