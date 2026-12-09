package liga.modelo;

import java.io.Serializable;

public class Partido implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Equipo equipoLocal;
    private final Equipo equipoVisitante;
    private Equipo ganador;

    public Partido(Equipo equipoLocal, Equipo equipoVisitante) {
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public Equipo getGanador() {
        return ganador;
    }

    public void setGanador(Equipo ganador) {
        if (ganador == null
                || (!ganador.equals(equipoLocal) && !ganador.equals(equipoVisitante))) {
            throw new IllegalArgumentException("El ganador debe ser uno de los equipos del partido.");
        }
        this.ganador = ganador;
    }

    @Override
    public String toString() {
        return equipoLocal + " vs " + equipoVisitante;
    }
}
