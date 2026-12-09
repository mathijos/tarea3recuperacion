package liga.controlador;

import liga.excepciones.NumeroEquiposInvalidoException;
import liga.excepciones.SorteoInvalidoException;
import liga.modelo.Torneo;

import java.io.IOException;

public class TorneoControlador {
    private Torneo torneo;
    private final String rutaArchivo;

    public TorneoControlador(String rutaArchivo) {
        this.torneo = new Torneo("Liga Profesional");
        this.rutaArchivo = rutaArchivo;
    }

    public Torneo getTorneo() {
        return torneo;
    }

    public void realizarSorteo()
            throws NumeroEquiposInvalidoException, SorteoInvalidoException {
        torneo.realizarSorteoCompleto();
    }

    public void guardarTorneo() throws IOException {
        torneo.guardar(rutaArchivo);
    }

    public void cargarTorneo()
            throws IOException, ClassNotFoundException {
        torneo = Torneo.cargar(rutaArchivo);
    }
}
