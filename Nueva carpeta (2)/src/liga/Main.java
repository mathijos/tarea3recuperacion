package liga;

import liga.controlador.TorneoControlador;
import liga.excepciones.NumeroEquiposInvalidoException;
import liga.excepciones.SorteoInvalidoException;
import liga.vista.ConsolaVista;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        ConsolaVista vista = new ConsolaVista();
        TorneoControlador controlador =
            new TorneoControlador("torneo.ser");

        boolean ejecutar = true;
        while (ejecutar) {
            vista.mostrarMenu();
            int opcion = vista.leerOpcion();

            try {
                switch (opcion) {
                    case 1:
                        controlador.realizarSorteo();
                        vista.mostrarMensaje("Sorteo realizado correctamente.");
                        vista.mostrarSorteo(controlador.getTorneo());
                        break;
                    case 2:
                        vista.mostrarSorteo(controlador.getTorneo());
                        break;
                    case 3:
                        controlador.guardarTorneo();
                        vista.mostrarMensaje("Torneo guardado en torneo.ser");
                        break;
                    case 4:
                        controlador.cargarTorneo();
                        vista.mostrarMensaje("Torneo cargado correctamente.");
                        vista.mostrarSorteo(controlador.getTorneo());
                        break;
                    case 0:
                        ejecutar = false;
                        break;
                    default:
                        vista.mostrarError("Opcion no valida.");
                }
            } catch (NumeroEquiposInvalidoException | SorteoInvalidoException error) {
                vista.mostrarError(error.getMessage());
            } catch (IOException error) {
                vista.mostrarError("Error de entrada/salida: " + error.getMessage());
            } catch (ClassNotFoundException error) {
                vista.mostrarError("No se pudo reconstruir el torneo: "
                    + error.getMessage());
            }
        }
        vista.cerrar();
        vista.mostrarMensaje("Programa finalizado.");
    }
}
