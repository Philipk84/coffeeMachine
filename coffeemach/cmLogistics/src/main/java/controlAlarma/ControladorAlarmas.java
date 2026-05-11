package controlAlarma;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import servicios.ServicioAbastecimientoPrx;
import servicios.ServicioBodegaPrx;
import servicios.ServicioComLogisticaPrx;
import tecnicoMantenimiento.EstadoOrdenTrabajo;
import tecnicoMantenimiento.OrdenTrabajo;
import zonaGeografica.ZonaGeografica;

public class ControladorAlarmas {

    private final ServicioComLogisticaPrx servidorCentral;
    private final Map<Integer, ServicioAbastecimientoPrx> maquinasCafe;
    private final ServicioBodegaPrx bodegaCentral;
    private final ZonaGeografica zonaGeografica = new ZonaGeografica();
    private int consecutivoOrdenTrabajo = 1;

    public ControladorAlarmas(ServicioComLogisticaPrx servidorCentral,
                              Map<Integer, ServicioAbastecimientoPrx> maquinasCafe,
                              ServicioBodegaPrx bodegaCentral) {
        this.servidorCentral = servidorCentral;
        this.maquinasCafe = maquinasCafe;
        this.bodegaCentral = bodegaCentral;
    }

    public boolean iniciarSesion(int codigoOperador, String password) {
        return servidorCentral.inicioSesion(codigoOperador, password);
    }

    public List<String> consultarMaquinasAsignadas(int codigoOperador) {
        return servidorCentral.asignacionMaquina(codigoOperador);
    }

    public List<AlarmaPendiente> consultarAlarmasPendientes(int codigoOperador) {
        List<String> datos = servidorCentral.asignacionMaquinasDesabastecidas(codigoOperador);
        List<AlarmaPendiente> alarmas = new ArrayList<>();

        if (datos == null) {
            return alarmas;
        }

        for (String dato : datos) {
            try {
                alarmas.add(AlarmaPendiente.desdeCadena(dato));
            } catch (Exception e) {
                System.out.println("No se pudo interpretar alarma: " + dato);
            }
        }

        return alarmas;
    }

    public OrdenTrabajo generarOrdenTrabajo(AlarmaPendiente alarma) {
        return new OrdenTrabajo(consecutivoOrdenTrabajo++, alarma);
    }

    public String resolverAlarma(OrdenTrabajo ordenTrabajo) {
        AlarmaPendiente alarma = ordenTrabajo.getAlarma();
        ordenTrabajo.setEstado(EstadoOrdenTrabajo.EN_PROCESO);

        ServicioAbastecimientoPrx maquinaCafe = maquinasCafe.get(alarma.getCodMaquina());

        if (maquinaCafe == null) {
            ordenTrabajo.setEstado(EstadoOrdenTrabajo.GENERADA);

            return "No hay endpoint configurado para la maquina "
                    + alarma.getCodMaquina()
                    + ". Revise CmLogistic.cfg y agregue una propiedad MaquinaCafe."
                    + alarma.getCodMaquina();
        }

        String ruta = zonaGeografica.calcularRuta(alarma.getUbicacion());

        String ordenEntrega = bodegaCentral.generarOrdenEntrega(
                alarma.getCodMaquina(),
                alarma.getTipoAlarma(),
                alarma.getDescripcion()
        );

        int idOrdenEntrega = extraerIdOrdenEntrega(ordenEntrega);

        String comprobante = bodegaCentral.entregarMateriales(
                idOrdenEntrega,
                alarma.getCodMaquina(),
                alarma.getTipoAlarma()
        );

        maquinaCafe.abastecer(
                alarma.getCodMaquina(),
                alarma.getTipoAlarma()
        );

        bodegaCentral.registrarRecepcionMateriales(
                idOrdenEntrega,
                "Recepcion confirmada por logistica para " + ordenTrabajo.toString()
        );

        ordenTrabajo.setComprobanteBodega(comprobante);
        ordenTrabajo.setEstado(EstadoOrdenTrabajo.RESUELTA);

        return ruta
                + "\n" + ordenTrabajo
                + "\nOrden entrega: " + ordenEntrega
                + "\nComprobante: " + comprobante;
    }

    private int extraerIdOrdenEntrega(String ordenEntrega) {
        String[] partes = ordenEntrega.split("#");
        return Integer.parseInt(partes[0].trim());
    }

    public List<String> consultarInventarioBodega() {
        return bodegaCentral.consultarInventario();
    }
}