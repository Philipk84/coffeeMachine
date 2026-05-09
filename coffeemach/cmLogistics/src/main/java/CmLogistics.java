import java.util.ArrayList;
import java.util.List;

import com.zeroc.Ice.Communicator;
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

            ServicioAbastecimientoPrx maquinaCafe = ServicioAbastecimientoPrx.checkedCast(
                    communicator.propertyToProxy("MaquinaCafe")
            );
            if (maquinaCafe == null) {
                System.out.println("No se pudo conectar con el servicio abastecer de coffeeMach.");
                return;
            }

            ServicioBodegaPrx bodegaCentral = ServicioBodegaPrx.checkedCast(
                    communicator.propertyToProxy("BodegaCentral")
            );
            if (bodegaCentral == null) {
                System.out.println("No se pudo conectar con el servicio Bodega de BodegaCentral.");
                return;
            }

            ControladorAlarmas controlador = new ControladorAlarmas(servidorCentral, maquinaCafe, bodegaCentral);
            MenuLogistica menu = new MenuLogistica(controlador);
            menu.iniciar();
        }
    }
}
