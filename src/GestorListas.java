import java.util.*;

public class GestorListas {
    private Map<String, ListaEnlazada> listasPorNombre = new TreeMap<>();
    private Map<String, ListaEnlazada> listasPorCarnet = new TreeMap<>();
    private ListaEnlazada listaPorNota = new ListaEnlazada("Lista general por nota descendente",
            (a, b) -> Double.compare(b.getNota(), a.getNota()));

    public void limpiar() {
        listasPorNombre.clear();
        listasPorCarnet.clear();
        listaPorNota = new ListaEnlazada("Lista general por nota descendente",
                (a, b) -> Double.compare(b.getNota(), a.getNota()));
    }

    public void agregarAlumno(Alumno alumno, boolean simular) {
        String grupo = alumno.getGrupo();

        listasPorNombre.putIfAbsent(grupo, new ListaEnlazada("Curso-Seccion " + grupo + " por nombre",
                Comparator.comparing(Alumno::getNombre, String.CASE_INSENSITIVE_ORDER)));

        listasPorCarnet.putIfAbsent(grupo, new ListaEnlazada("Curso-Seccion " + grupo + " por carnet",
                Comparator.comparingLong(Alumno::getCarnet)));

        listasPorNombre.get(grupo).insertarOrdenado(alumno, simular);
        listasPorCarnet.get(grupo).insertarOrdenado(alumno, false);
        listaPorNota.insertarOrdenado(alumno, false);
    }

    public boolean hayDatos() {
        return !listasPorNombre.isEmpty();
    }

    public void mostrarAscendentePorNombre() {
        for (String grupo : listasPorNombre.keySet()) {
            System.out.println("\nCurso-Seccion: " + grupo);
            listasPorNombre.get(grupo).mostrarPorNombre();
        }
    }

    public void mostrarAscendentePorCarnet() {
        for (String grupo : listasPorCarnet.keySet()) {
            System.out.println("\nCurso-Seccion: " + grupo);
            listasPorCarnet.get(grupo).mostrarPorCarnet();
        }
    }

    public void mostrarDescendentePorNota(boolean simular) {
        if (simular) {
            System.out.println("\nSimulacion de lista general ordenada por nota descendente:");
            listaPorNota.dibujarLista();
            System.out.println();
        }
        listaPorNota.mostrarPorNota();
    }

    public void mostrarCincoAltasYBajasPorSeccion() {
        for (String grupo : listasPorNombre.keySet()) {
            ArrayList<Alumno> alumnos = convertirAArrayList(listasPorNombre.get(grupo));
            alumnos.sort((a, b) -> Double.compare(b.getNota(), a.getNota()));

            System.out.println("\nCurso-Seccion: " + grupo);
            System.out.println("5 notas mas altas:");
            mostrarLimite(alumnos, 0, Math.min(5, alumnos.size()));

            System.out.println("5 notas mas bajas:");
            alumnos.sort(Comparator.comparingDouble(Alumno::getNota));
            mostrarLimite(alumnos, 0, Math.min(5, alumnos.size()));
        }
    }

    public void mostrarPromediosPorSeccion() {
        for (String grupo : listasPorNombre.keySet()) {
            ListaEnlazada lista = listasPorNombre.get(grupo);
            System.out.printf("Curso-Seccion: %-8s Promedio: %.2f%n", grupo, lista.promedio());
        }
    }

    private ArrayList<Alumno> convertirAArrayList(ListaEnlazada lista) {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        Nodo actual = lista.getInicio();
        while (actual != null) {
            alumnos.add(actual.alumno);
            actual = actual.siguiente;
        }
        return alumnos;
    }

    private void mostrarLimite(ArrayList<Alumno> alumnos, int inicio, int fin) {
        for (int i = inicio; i < fin; i++) {
            Alumno a = alumnos.get(i);
            System.out.printf("Nota: %-8.2f Alumno: %-25s Carnet: %-12d Curso: %s Seccion: %s%n",
                    a.getNota(), a.getNombre(), a.getCarnet(), a.getCodigoCurso(), a.getSeccion());
        }
    }
}
