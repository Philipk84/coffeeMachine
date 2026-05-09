package tecnicoMantenimiento;

import java.util.Date;

import controlAlarma.AlarmaPendiente;

public class OrdenTrabajo {
    private int id;
    private AlarmaPendiente alarma;
    private EstadoOrdenTrabajo estado;
    private Date fechaCreacion;
    private String comprobanteBodega;

    public OrdenTrabajo(int id, AlarmaPendiente alarma) {
        this.id = id;
        this.alarma = alarma;
        this.estado = EstadoOrdenTrabajo.GENERADA;
        this.fechaCreacion = new Date();
    }

    public int getId() {
        return id;
    }

    public AlarmaPendiente getAlarma() {
        return alarma;
    }

    public EstadoOrdenTrabajo getEstado() {
        return estado;
    }

    public void setEstado(EstadoOrdenTrabajo estado) {
        this.estado = estado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public String getComprobanteBodega() {
        return comprobanteBodega;
    }

    public void setComprobanteBodega(String comprobanteBodega) {
        this.comprobanteBodega = comprobanteBodega;
    }

    @Override
    public String toString() {
        return "OT-" + id + " | " + estado + " | " + alarma.toString();
    }
}
