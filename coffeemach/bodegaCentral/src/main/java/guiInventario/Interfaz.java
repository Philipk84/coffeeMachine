package guiInventario;

import java.util.List;
import java.util.Scanner;

import bodega.Bodega;

public class Interfaz implements Runnable {

    private final Bodega bodega;

    public Interfaz(Bodega bodega) {
        this.bodega = bodega;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n====== BODEGA CENTRAL ======");
            System.out.println("1. Consultar monedas");
            System.out.println("2. Consultar ingredientes");
            System.out.println("3. Consultar suministros");
            System.out.println("4. Salir del menu");
            System.out.print("Opcion: ");

            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1":
                    imprimir(bodega.consultarMonedas());
                    break;
                case "2":
                    imprimir(bodega.consultarIngredientes());
                    break;
                case "3":
                    imprimir(bodega.consultarSuministros());
                    break;
                case "4":
                    continuar = false;
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        }
    }

    private void imprimir(List<String> datos) {
        if (datos == null || datos.isEmpty()) {
            System.out.println("Sin datos.");
            return;
        }
        for (String dato : datos) {
            System.out.println(dato);
        }
    }
}
