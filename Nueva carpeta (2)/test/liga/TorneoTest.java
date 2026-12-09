package liga;

import liga.excepciones.NumeroEquiposInvalidoException;
import liga.excepciones.SorteoInvalidoException;
import liga.modelo.Partido;
import liga.modelo.Torneo;

import java.util.List;
import java.util.Map;

public class TorneoTest {
    public static void main(String[] args) {
        Torneo torneo = new Torneo("Liga Profesional");

        try {
            torneo.realizarSorteoCompleto();
            Map<String, List<Partido>> etapas = torneo.getEtapas();

            if (etapas.size() != 4) {
                throw new AssertionError("Debe haber 4 etapas.");
            }
            if (etapas.get("Octavos de final").size() != 8
                    || etapas.get("Cuartos de final").size() != 4
                    || etapas.get("Semifinal").size() != 2
                    || etapas.get("Final").size() != 1) {
                throw new AssertionError("La cantidad de partidos por etapa es incorrecta.");
            }
            System.out.println("Prueba del sorteo completada correctamente.");
        } catch (NumeroEquiposInvalidoException
                | SorteoInvalidoException error) {
            throw new AssertionError(error.getMessage(), error);
        }
    }
}
