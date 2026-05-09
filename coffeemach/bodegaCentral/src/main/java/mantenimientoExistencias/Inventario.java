package mantenimientoExistencias;

import java.util.List;

public interface Inventario {
    void abastecerSuministros();
    void abastecerMonedas();
    void abastecerIngredientes();

    List<String> consultarInventario();
    String retirarParaAlarma(int tipoAlarma);
    void abastecerExistencia(String codigo, int cantidad);
}
