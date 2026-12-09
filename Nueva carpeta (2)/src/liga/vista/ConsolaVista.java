package liga.vista;

import liga.modelo.Partido;
import liga.modelo.Torneo;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsolaVista {
    private final Scanner scanner;

    public ConsolaVista() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        System.out.println("\n===== " + "LIGA PROFESIONAL" + " =====");
        System.out.println("1. Realizar sorteo completo");
        System.out.println("2. Mostrar sorteo");
        System.out.println("3. Guardar torneo");
        System.out.println("4. Cargar torneo");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    public int leerOpcion() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Ingrese una opcion valida: ");
        }
        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    public void mostrarSorteo(Torneo torneo) {
        Map<String, List<Partido>> etapas = torneo.getEtapas();
        if (etapas.isEmpty()) {
            System.out.println("No hay un sorteo realizado. Seleccione la opcion 1.");
            return;
        }

        System.out.println("\nSorteo: " + torneo.getNombre());
        for (Map.Entry<String, List<Partido>> etapa : etapas.entrySet()) {
            System.out.println("\n" + etapa.getKey());
            int numero = 1;
            for (Partido partido : etapa.getValue()) {
                String resultado = partido.getGanador() == null
                    ? ""
                    : " -> clasifica " + partido.getGanador();
                System.out.println(numero + ". " + partido + resultado);
                numero++;
            }
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String mensaje) {
        System.err.println("ERROR: " + mensaje);
    }

    public void cerrar() {
        scanner.close();
    }
}
