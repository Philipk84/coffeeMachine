import java.util.ArrayList;
import java.util.List;

import com.zeroc.Ice.Communicator;
import com.zeroc.Ice.ObjectAdapter;
import com.zeroc.Ice.Util;

import bodega.BodegaServiceImpl;
import guiInventario.Interfaz;
import mantenimientoExistencias.InventarioLocal;

public class BodegaCentral {

    public static void main(String[] args) {
        List<String> extArgs = new ArrayList<>();
        try (Communicator communicator = Util.initialize(args, "BodegaCentral.cfg", extArgs)) {
            InventarioLocal inventario = new InventarioLocal();
            BodegaServiceImpl servicioBodega = new BodegaServiceImpl(inventario);

            ObjectAdapter adapter = communicator.createObjectAdapter("Bodega");
            adapter.add(servicioBodega, Util.stringToIdentity("Bodega"));
            adapter.activate();

            System.out.println("BodegaCentral iniciado. Servicio Ice publicado como Bodega.");
            System.out.println("Endpoint: " + communicator.getProperties().getProperty("Bodega.Endpoints"));

            Thread consola = new Thread(new Interfaz(servicioBodega));
            consola.setDaemon(true);
            consola.start();

            communicator.waitForShutdown();
        }
    }
}
