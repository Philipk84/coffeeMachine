package bodega;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.zeroc.Ice.Current;

import mantenimientoExistencias.Inventario;
import servicios.ServicioBodega;

public class BodegaServiceImpl implements ServicioBodega, Bodega {

    private final Inventario inventario;
    private final Map<Integer, OrdenEntrega> ordenes = new LinkedHashMap<>();
    private int consecutivoOrden = 1;

    public BodegaServiceImpl(Inventario inventario) {
        this.inventario = inventario;
    }

    @Override
    public List<String> consultarInventario(Current current) {
        return inventario.consultarInventario();
    }

    @Override
    public String generarOrdenEntrega(int codMaquina, int tipoAlarma, String descripcion, Current current) {
        OrdenEntrega orden = new OrdenEntrega(consecutivoOrden++, codMaquina, tipoAlarma, descripcion);
        ordenes.put(orden.getId(), orden);
        return orden.toString();
    }

    @Override
    public String entregarMateriales(int idOrden, int codMaquina, int tipoAlarma, Current current) {
        OrdenEntrega orden = ordenes.get(idOrden);
        if (orden == null) {
            return "ERROR#- Orden de entrega no existe: " + idOrden;
        }
        if (orden.getCodMaquina() != codMaquina) {
            return "ERROR#- La orden no corresponde a la maquina " + codMaquina;
        }

        String retiro = inventario.retirarParaAlarma(tipoAlarma);
        orden.setEstado(EstadoOrdenEntrega.ENTREGADA);
        return "ENTREGADA#" + orden.toString() + "#" + retiro;
    }

    @Override
    public void registrarRecepcionMateriales(int idOrden, String evidencia, Current current) {
        OrdenEntrega orden = ordenes.get(idOrden);
        if (orden != null) {
            orden.setEstado(EstadoOrdenEntrega.RECEPCION_CONFIRMADA);
            orden.setEvidenciaRecepcion(evidencia);
        }
    }

    @Override
    public List<String> consultarMonedas() {
        return filtrarInventario("MONONEDAS");
    }

    @Override
    public List<String> consultarIngredientes() {
        return filtrarInventario("INGREDIENTES");
    }

    @Override
    public List<String> consultarSuministros() {
        return filtrarInventario("SUMINISTROS");
    }

    private List<String> filtrarInventario(String prefijo) {
        List<String> filtrados = new ArrayList<>();
        for (String item : inventario.consultarInventario()) {
            if (item.startsWith(prefijo)) {
                filtrados.add(item);
            }
        }
        return filtrados;
    }

    @Override
    public String entregaKitReparacion(int idOrden, int codMaquina) {
        return entregarMateriales(idOrden, codMaquina, 6, null);
    }

    @Override
    public String retirarExistencias(int tipoAlarma) {
        return inventario.retirarParaAlarma(tipoAlarma);
    }

    @Override
    public void abastecerExistencia(String codigo, int cantidad) {
        inventario.abastecerExistencia(codigo, cantidad);
    }

    @Override
    public String separarExistencias(int idOrden, int tipoAlarma) {
        OrdenEntrega orden = ordenes.get(idOrden);
        if (orden == null) {
            return "ERROR#- Orden de entrega no existe: " + idOrden;
        }
        orden.setEstado(EstadoOrdenEntrega.MATERIALES_SEPARADOS);
        return "SEPARADA#" + orden.toString() + "#tipoAlarma=" + tipoAlarma;
    }
}
