package bodega;

import java.util.Date;

public class OrdenEntrega {
    private int id;
    private int codMaquina;
    private int tipoAlarma;
    private String descripcion;
    private EstadoOrdenEntrega estado;
    private Date fechaCreacion;
    private String evidenciaRecepcion;

    public OrdenEntrega(int id, int codMaquina, int tipoAlarma, String descripcion) {
        this.id = id;
        this.codMaquina = codMaquina;
        this.tipoAlarma = tipoAlarma;
        this.descripcion = descripcion;
        this.estado = EstadoOrdenEntrega.GENERADA;
        this.fechaCreacion = new Date();
    }

    public int getId() {
        return id;
    }

    public int getCodMaquina() {
        return codMaquina;
    }

    public int getTipoAlarma() {
        return tipoAlarma;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public EstadoOrdenEntrega getEstado() {
        return estado;
    }

    public void setEstado(EstadoOrdenEntrega estado) {
        this.estado = estado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public String getEvidenciaRecepcion() {
        return evidenciaRecepcion;
    }

    public void setEvidenciaRecepcion(String evidenciaRecepcion) {
        this.evidenciaRecepcion = evidenciaRecepcion;
    }

    @Override
    public String toString() {
        return "Id Orden: " + id + "\n"+
        "Cod Maquina: " + codMaquina + "\n"+
        "Tipo Alarma: " + tipoAlarma + "\n"+
        "Descripcion: " + descripcion + "\n"+
        "Estado: " + estado + "\n"+
        "Fecha Creacion: " + fechaCreacion;
    }
}
