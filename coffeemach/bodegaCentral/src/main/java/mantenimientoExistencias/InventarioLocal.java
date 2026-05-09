package mantenimientoExistencias;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InventarioLocal implements Inventario {

    private final Map<String, ItemInventario> items = new LinkedHashMap<>();

    public InventarioLocal() {
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        items.put("MON100", new ItemInventario("MON100", "Monedas de 100", 200, 40, 50));
        items.put("MON200", new ItemInventario("MON200", "Monedas de 200", 200, 40, 50));
        items.put("MON500", new ItemInventario("MON500", "Monedas de 500", 200, 40, 50));
        items.put("ING", new ItemInventario("ING", "Kit de ingredientes", 80, 10, 20));
        items.put("SUM", new ItemInventario("SUM", "Kit de suministros", 80, 10, 20));
        items.put("REP", new ItemInventario("REP", "Kit de reparacion", 30, 5, 10));
    }

    @Override
    public void abastecerSuministros() {
        abastecerExistencia("SUM", 20);
    }

    @Override
    public void abastecerMonedas() {
        abastecerExistencia("MON100", 50);
        abastecerExistencia("MON200", 50);
        abastecerExistencia("MON500", 50);
    }

    @Override
    public void abastecerIngredientes() {
        abastecerExistencia("ING", 20);
    }

    @Override
    public List<String> consultarInventario() {
        List<String> salida = new ArrayList<>();
        for (ItemInventario item : items.values()) {
            salida.add(item.toString());
        }
        return salida;
    }

    @Override
    public String retirarParaAlarma(int tipoAlarma) {
        ItemInventario item = itemParaAlarma(tipoAlarma);
        if (item == null) {
            return "NO_APLICA#No hay material asociado a la alarma " + tipoAlarma;
        }

        int cantidad = item.getCantidadReposicion();
        item.retirar(cantidad);

        String mensaje = "RETIRADO#" + item.getCodigo() + "#" + item.getNombre() + "#" + cantidad;
        if (item.requiereReposicion()) {
            mensaje += "#REQUIERE_REPOSICION";
        }
        return mensaje;
    }

    private ItemInventario itemParaAlarma(int tipoAlarma) {
        switch (tipoAlarma) {
            case 1:
                return items.get("ING");
            case 2:
                return items.get("MON100");
            case 3:
                return items.get("MON200");
            case 4:
                return items.get("MON500");
            case 5:
                return items.get("SUM");
            case 6:
                return items.get("REP");
            default:
                return items.get("SUM");
        }
    }

    @Override
    public void abastecerExistencia(String codigo, int cantidad) {
        ItemInventario item = items.get(codigo);
        if (item != null) {
            item.abastecer(cantidad);
        }
    }
}
