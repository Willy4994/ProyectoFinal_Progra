import java.util.Comparator;

public class ListaEnlazada {
    private Nodo inicio;
    private Comparator<Alumno> comparador;
    private String nombreLista;

    public ListaEnlazada(String nombreLista, Comparator<Alumno> comparador) {
        this.nombreLista = nombreLista;
        this.comparador = comparador;
        this.inicio = null;
    }

    public void insertarOrdenado(Alumno alumno, boolean simular) {
        Nodo nuevo = new Nodo(alumno);

        if (inicio == null || comparador.compare(alumno, inicio.alumno) <= 0) {
            nuevo.siguiente = inicio;
            inicio = nuevo;
        } else {
            Nodo actual = inicio;
            while (actual.siguiente != null && comparador.compare(alumno, actual.siguiente.alumno) > 0) {
                actual = actual.siguiente;
            }
            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }

        if (simular) {
            System.out.println("\nInsertando en " + nombreLista + ": " + alumno.getNombre());
            dibujarLista();
        }
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    public Nodo getInicio() {
        return inicio;
    }

    public int contar() {
        int total = 0;
        Nodo actual = inicio;
        while (actual != null) {
            total++;
            actual = actual.siguiente;
        }
        return total;
    }

    public double promedio() {
        if (inicio == null) return 0;
        double suma = 0;
        int cantidad = 0;
        Nodo actual = inicio;
        while (actual != null) {
            suma += actual.alumno.getNota();
            cantidad++;
            actual = actual.siguiente;
        }
        return suma / cantidad;
    }

    public void mostrarPorNombre() {
        if (inicio == null) {
            System.out.println("No hay datos en la lista.");
            return;
        }
        Nodo actual = inicio;
        while (actual != null) {
            Alumno a = actual.alumno;
            System.out.printf("%-25s Carnet: %-12d Nota: %.2f%n", a.getNombre(), a.getCarnet(), a.getNota());
            actual = actual.siguiente;
        }
    }

    public void mostrarPorCarnet() {
        if (inicio == null) {
            System.out.println("No hay datos en la lista.");
            return;
        }
        Nodo actual = inicio;
        while (actual != null) {
            Alumno a = actual.alumno;
            System.out.printf("Carnet: %-12d Nombre: %-25s Nota: %.2f%n", a.getCarnet(), a.getNombre(), a.getNota());
            actual = actual.siguiente;
        }
    }

    public void mostrarPorNota() {
        if (inicio == null) {
            System.out.println("No hay datos en la lista.");
            return;
        }
        Nodo actual = inicio;
        while (actual != null) {
            Alumno a = actual.alumno;
            System.out.printf("Nota: %-8.2f Carnet: %-12d Nombre: %-25s Curso: %s Seccion: %s%n",
                    a.getNota(), a.getCarnet(), a.getNombre(), a.getCodigoCurso(), a.getSeccion());
            actual = actual.siguiente;
        }
    }

    public void dibujarLista() {
        Nodo actual = inicio;
        while (actual != null) {
            Alumno a = actual.alumno;
            System.out.print("[" + a.getNombre() + " | " + a.getCarnet() + " | " + a.getNota() + "] -> ");
            actual = actual.siguiente;
        }
        System.out.println("NULL");
    }
}
