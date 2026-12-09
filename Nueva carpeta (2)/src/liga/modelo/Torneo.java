package liga.modelo;

import liga.excepciones.NumeroEquiposInvalidoException;
import liga.excepciones.SorteoInvalidoException;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class Torneo implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final List<Equipo> equipos;
    private final Map<String, List<Partido>> etapas;
    private final Set<String> enfrentamientosUtilizados;

    public Torneo(String nombre) {
        this.nombre = nombre;
        this.equipos = crearEquiposIniciales();
        this.etapas = new LinkedHashMap<>();
        this.enfrentamientosUtilizados = new LinkedHashSet<>();
    }

    private List<Equipo> crearEquiposIniciales() {
        String[] nombres = {
            "Barcelona SC", "Liga de Quito", "Emelec", "Universidad Catolica",
            "Independiente del Valle", "Deportivo Cuenca", "Aucas", "El Nacional",
            "Macara", "Tecnico Universitario", "Orense", "Delfin",
            "Mushuc Runa", "Libertad FC", "Imbabura", "Vinotinto Ecuador"
        };

        List<Equipo> equiposIniciales = new ArrayList<>();
        for (int i = 0; i < nombres.length; i++) {
            equiposIniciales.add(new Equipo(i + 1, nombres[i]));
        }
        return equiposIniciales;
    }

    public void realizarSorteoCompleto()
            throws NumeroEquiposInvalidoException, SorteoInvalidoException {
        etapas.clear();
        enfrentamientosUtilizados.clear();

        List<Equipo> participantes = new ArrayList<>(equipos);
        validarNumeroEquipos(participantes.size());
        Random random = new Random();

        while (participantes.size() >= 2) {
            String nombreEtapa = nombreEtapa(participantes.size());
            List<Partido> partidos =
                sortearEtapaRecursiva(participantes, nombreEtapa);
            etapas.put(nombreEtapa, partidos);

            if (participantes.size() == 2) {
                break;
            }

            List<Equipo> clasificados = new ArrayList<>();
            for (Partido partido : partidos) {
                Equipo ganador = random.nextBoolean()
                    ? partido.getEquipoLocal()
                    : partido.getEquipoVisitante();
                partido.setGanador(ganador);
                clasificados.add(ganador);
            }
            participantes = clasificados;
        }
    }

    private List<Partido> sortearEtapaRecursiva(
            List<Equipo> participantes,
            String nombreEtapa)
            throws NumeroEquiposInvalidoException, SorteoInvalidoException {
        validarNumeroEquipos(participantes.size());

        List<Equipo> equiposAleatorios = new ArrayList<>(participantes);
        Collections.shuffle(equiposAleatorios);
        List<Partido> partidos = new ArrayList<>();

        boolean emparejado = emparejarRecursivamente(
            equiposAleatorios, 0, partidos);

        if (!emparejado) {
            throw new SorteoInvalidoException(
                "No fue posible completar el sorteo recursivo de " + nombreEtapa + ".");
        }
        return partidos;
    }

    private boolean emparejarRecursivamente(
            List<Equipo> equipos,
            int posicion,
            List<Partido> partidos) {
        if (posicion == equipos.size()) {
            return true;
        }

        Equipo equipoLocal = equipos.get(posicion);
        for (int i = posicion + 1; i < equipos.size(); i++) {
            Equipo equipoVisitante = equipos.get(i);
            if (equipoLocal.equals(equipoVisitante)) {
                throw new IllegalArgumentException(
                    "Un equipo no puede enfrentarse consigo mismo.");
            }

            String clave = crearClaveEnfrentamiento(
                equipoLocal, equipoVisitante);
            if (enfrentamientosUtilizados.contains(clave)) {
                continue;
            }

            Collections.swap(equipos, posicion + 1, i);
            Partido partido = new Partido(
                equipoLocal, equipos.get(posicion + 1));
            partidos.add(partido);
            enfrentamientosUtilizados.add(clave);

            if (emparejarRecursivamente(
                    equipos, posicion + 2, partidos)) {
                return true;
            }

            enfrentamientosUtilizados.remove(clave);
            partidos.remove(partidos.size() - 1);
            Collections.swap(equipos, posicion + 1, i);
        }
        return false;
    }

    private String crearClaveEnfrentamiento(
            Equipo primerEquipo,
            Equipo segundoEquipo) {
        int menorId = Math.min(primerEquipo.getId(), segundoEquipo.getId());
        int mayorId = Math.max(primerEquipo.getId(), segundoEquipo.getId());
        return menorId + "-" + mayorId;
    }

    public void validarNumeroEquipos(int numeroEquipos)
            throws NumeroEquiposInvalidoException {
        if (numeroEquipos < 2
                || (numeroEquipos & (numeroEquipos - 1)) != 0) {
            throw new NumeroEquiposInvalidoException(
                "El numero de equipos (" + numeroEquipos
                    + ") no es valido para eliminacion directa.");
        }
    }

    private String nombreEtapa(int numeroEquipos) {
        switch (numeroEquipos) {
            case 16:
                return "Octavos de final";
            case 8:
                return "Cuartos de final";
            case 4:
                return "Semifinal";
            case 2:
                return "Final";
            default:
                throw new IllegalArgumentException(
                    "La etapa no corresponde a una fase valida.");
        }
    }

    public void guardar(String rutaArchivo) throws IOException {
        try (ObjectOutputStream salida =
                 new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            salida.writeObject(this);
        }
    }

    public static Torneo cargar(String rutaArchivo)
            throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada =
                 new ObjectInputStream(new FileInputStream(rutaArchivo))) {
            return (Torneo) entrada.readObject();
        }
    }

    public String getNombre() {
        return nombre;
    }

    public List<Equipo> getEquipos() {
        return Collections.unmodifiableList(equipos);
    }

    public Map<String, List<Partido>> getEtapas() {
        return Collections.unmodifiableMap(etapas);
    }
}
