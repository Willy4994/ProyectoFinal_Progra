import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Proyecto03 {
    private static Scanner scanner = new Scanner(System.in);
    private static String archivoActual = null;
    private static GestorListas gestor = new GestorListas();
    private static boolean datosCargados = false;

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            ejecutarOpcion(opcion);
        } while (opcion != 8);
    }

    private static void mostrarMenu() {
        System.out.println("\n============================================");
        System.out.println(" PROYECTO 3 - LISTA ENLAZADA ORDENADA");
        System.out.println("============================================");
        System.out.println("1. Establecer y visualizar archivo original");
        System.out.println("2. Cargar datos a las listas con simulacion");
        System.out.println("3. Ver datos por Nombre ascendente por seccion");
        System.out.println("4. Ver datos por Carnet ascendente por seccion");
        System.out.println("5. Ver datos por Nota descendente general");
        System.out.println("6. Ver 5 notas mas altas y 5 mas bajas por seccion");
        System.out.println("7. Ver promedio por seccion");
        System.out.println("8. Salir");
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                establecerArchivo();
                break;
            case 2:
                cargarDatosConSimulacion();
                break;
            case 3:
                if (validarDatosCargados()) gestor.mostrarAscendentePorNombre();
                break;
            case 4:
                if (validarDatosCargados()) gestor.mostrarAscendentePorCarnet();
                break;
            case 5:
                if (validarDatosCargados()) gestor.mostrarDescendentePorNota(true);
                break;
            case 6:
                if (validarDatosCargados()) gestor.mostrarCincoAltasYBajasPorSeccion();
                break;
            case 7:
                if (validarDatosCargados()) gestor.mostrarPromediosPorSeccion();
                break;
            case 8:
                System.out.println("Programa finalizado.");
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }

    private static void establecerArchivo() {
        System.out.print("Ingrese el nombre o ruta del archivo de datos: ");
        String nombreArchivo = scanner.nextLine();

        if (!ArchivoUtil.existeArchivo(nombreArchivo)) {
            System.out.println("El archivo no existe. Verifique el nombre o la ruta.");
            return;
        }

        archivoActual = nombreArchivo;
        datosCargados = false;
        gestor.limpiar();

        try {
            ArchivoUtil.mostrarArchivo(archivoActual);
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    private static void cargarDatosConSimulacion() {
        if (archivoActual == null) {
            System.out.println("Primero debe seleccionar el archivo en la opcion 1.");
            return;
        }

        try {
            ArrayList<Alumno> alumnos = ArchivoUtil.leerAlumnos(archivoActual);
            gestor.limpiar();

            System.out.println("\nCargando alumnos a listas enlazadas ordenadas...");
            for (Alumno alumno : alumnos) {
                gestor.agregarAlumno(alumno, true);
            }

            datosCargados = true;
            System.out.println("\nDatos cargados correctamente. Total de registros: " + alumnos.size());
        } catch (IOException e) {
            System.out.println("Error al cargar datos: " + e.getMessage());
        }
    }

    private static boolean validarDatosCargados() {
        if (!datosCargados || !gestor.hayDatos()) {
            System.out.println("Primero debe cargar los datos en la opcion 2.");
            return false;
        }
        return true;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }
}
