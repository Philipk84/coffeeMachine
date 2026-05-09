package gui;

import java.util.List;
import java.util.Scanner;

import controlAlarma.AlarmaPendiente;
import controlAlarma.ControladorAlarmas;
import tecnicoMantenimiento.OrdenTrabajo;

public class MenuLogistica {

    private final ControladorAlarmas controlador;
    private final Scanner scanner = new Scanner(System.in);
    private int codigoOperador;

    public MenuLogistica(ControladorAlarmas controlador) {
        this.controlador = controlador;
    }

    public void iniciar() {
        System.out.println("====================================");
        System.out.println("          CM LOGISTICS");
        System.out.println("====================================");

        if (!login()) {
            System.out.println("No fue posible iniciar sesion.");
            return;
        }

        boolean continuar = true;
        while (continuar) {
            System.out.println("\n========= MENU LOGISTICA =========");
            System.out.println("1. Ver maquinas asignadas");
            System.out.println("2. Ver alarmas pendientes");
            System.out.println("3. Resolver alarma");
            System.out.println("4. Consultar inventario bodega");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");

            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1":
                    imprimir(controlador.consultarMaquinasAsignadas(codigoOperador));
                    break;
                case "2":
                    imprimirAlarmas(controlador.consultarAlarmasPendientes(codigoOperador));
                    break;
                case "3":
                    resolverAlarma();
                    break;
                case "4":
                    imprimir(controlador.consultarInventarioBodega());
                    break;
                case "5":
                    continuar = false;
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        }
    }

    private boolean login() {
        System.out.print("Codigo operador: ");
        codigoOperador = Integer.parseInt(scanner.nextLine());

        System.out.print("Password: ");
        String password = scanner.nextLine();

        return controlador.iniciarSesion(codigoOperador, password);
    }

    private void resolverAlarma() {
        List<AlarmaPendiente> alarmas = controlador.consultarAlarmasPendientes(codigoOperador);
        if (alarmas.isEmpty()) {
            System.out.println("No hay alarmas pendientes para este operador.");
            return;
        }

        imprimirAlarmas(alarmas);
        System.out.print("Seleccione el numero de alarma a resolver: ");
        int indice = Integer.parseInt(scanner.nextLine()) - 1;
        if (indice < 0 || indice >= alarmas.size()) {
            System.out.println("Seleccion invalida.");
            return;
        }

        AlarmaPendiente alarma = alarmas.get(indice);
        OrdenTrabajo ordenTrabajo = controlador.generarOrdenTrabajo(alarma);
        String resultado = controlador.resolverAlarma(ordenTrabajo);
        System.out.println("\nResultado:");
        System.out.println(resultado);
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

    private void imprimirAlarmas(List<AlarmaPendiente> alarmas) {
        if (alarmas == null || alarmas.isEmpty()) {
            System.out.println("Sin alarmas pendientes.");
            return;
        }
        for (int i = 0; i < alarmas.size(); i++) {
            System.out.println((i + 1) + ". " + alarmas.get(i));
        }
    }
}
