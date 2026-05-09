package controlAlarma;

public class AlarmaPendiente {
    private int codMaquina;
    private String ubicacion;
    private String fechaInicial;
    private int tipoAlarma;
    private String descripcion;

    public AlarmaPendiente(int codMaquina, String ubicacion, String fechaInicial, int tipoAlarma, String descripcion) {
        this.codMaquina = codMaquina;
        this.ubicacion = ubicacion;
        this.fechaInicial = fechaInicial;
        this.tipoAlarma = tipoAlarma;
        this.descripcion = descripcion;
    }

    public static AlarmaPendiente desdeCadena(String dato) {
        String[] partes = dato.split("#");
        int codMaquina = Integer.parseInt(partes[0].trim());
        String ubicacion = partes.length > 1 ? partes[1] : "Sin ubicacion";
        String fecha = partes.length > 2 ? partes[2] : "Sin fecha";
        int tipoAlarma = partes.length > 3 ? Integer.parseInt(partes[3].trim()) : 0;
        String descripcion = partes.length > 4 ? partes[4] : "Sin descripcion";
        return new AlarmaPendiente(codMaquina, ubicacion, fecha, tipoAlarma, descripcion);
    }

    public int getCodMaquina() {
        return codMaquina;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getFechaInicial() {
        return fechaInicial;
    }

    public int getTipoAlarma() {
        return tipoAlarma;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return "Maquina " + codMaquina + " | " + ubicacion + " | " + fechaInicial + " | alarma " + tipoAlarma + " | " + descripcion;
    }
}
