import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.zeroc.Ice.Communicator;
import com.zeroc.Ice.Properties;
import com.zeroc.Ice.Util;

import controlAlarma.ControladorAlarmas;
import gui.MenuLogistica;
import servicios.ServicioAbastecimientoPrx;
import servicios.ServicioBodegaPrx;
import servicios.ServicioComLogisticaPrx;

public class CmLogistics {

    public static void main(String[] args) {
        List<String> extArgs = new ArrayList<>();

        try (Communicator communicator = Util.initialize(args, "CmLogistic.cfg", extArgs)) {

            ServicioComLogisticaPrx servidorCentral = ServicioComLogisticaPrx.checkedCast(
                    communicator.propertyToProxy("ServerCentral")
            );

            if (servidorCentral == null) {
                System.out.println("No se pudo conectar con el servicio logistica del ServidorCentral.");
                return;
            }

            ServicioBodegaPrx bodegaCentral = ServicioBodegaPrx.checkedCast(
                    communicator.propertyToProxy("BodegaCentral")
            );

            if (bodegaCentral == null) {
                System.out.println("No se pudo conectar con el servicio Bodega de BodegaCentral.");
                return;
            }

            Map<Integer, ServicioAbastecimientoPrx> maquinasCafe = cargarMaquinasCafe(communicator);

            if (maquinasCafe.isEmpty()) {
                System.out.println("No hay maquinas de cafe configuradas en CmLogistic.cfg.");
                System.out.println("Debe configurar propiedades como:");
                System.out.println("MaquinaCafe.1 = abastecer:tcp -h localhost -p 12346");
                System.out.println("MaquinaCafe.2 = abastecer:tcp -h localhost -p 12348");
                return;
            }

            System.out.println("Maquinas de cafe configuradas en Logistics:");
            for (Integer idMaquina : maquinasCafe.keySet()) {
                System.out.println("- Maquina " + idMaquina);
            }

            ControladorAlarmas controlador = new ControladorAlarmas(
                    servidorCentral,
                    maquinasCafe,
                    bodegaCentral
            );

            MenuLogistica menu = new MenuLogistica(controlador);
            menu.iniciar();

        } catch (Exception e) {
            System.out.println("Error ejecutando CmLogistics:");
            e.printStackTrace();
        }
    }

    private static Map<Integer, ServicioAbastecimientoPrx> cargarMaquinasCafe(Communicator communicator) {
        Map<Integer, ServicioAbastecimientoPrx> maquinasCafe = new HashMap<>();

        Properties properties = communicator.getProperties();

        Map<String, String> propiedadesMaquinas = properties.getPropertiesForPrefix("MaquinaCafe.");

        for (String nombrePropiedad : propiedadesMaquinas.keySet()) {
            try {
                String idTexto = nombrePropiedad.substring("MaquinaCafe.".length());
                int idMaquina = Integer.parseInt(idTexto);

                ServicioAbastecimientoPrx proxy = ServicioAbastecimientoPrx.checkedCast(
                        communicator.propertyToProxy(nombrePropiedad)
                );

                if (proxy == null) {
                    System.out.println("No se pudo conectar con " + nombrePropiedad);
                    continue;
                }

                maquinasCafe.put(idMaquina, proxy);

            } catch (Exception e) {
                System.out.println("No se pudo cargar la propiedad: " + nombrePropiedad);
                e.printStackTrace();
            }
        }

        return maquinasCafe;
    }
}