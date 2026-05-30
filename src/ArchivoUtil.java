import java.io.*;
import java.util.ArrayList;

public class ArchivoUtil {
    public static boolean existeArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        return archivo.exists() && archivo.isFile();
    }

    public static void mostrarArchivo(String nombreArchivo) throws IOException {
        BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));
        String linea;
        int contador = 1;
        System.out.println("\nContenido original del archivo:");
        while ((linea = lector.readLine()) != null) {
            System.out.println(contador + ". " + linea);
            contador++;
        }
        lector.close();
    }

    public static ArrayList<Alumno> leerAlumnos(String nombreArchivo) throws IOException {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));
        String linea;
        int numeroLinea = 1;

        while ((linea = lector.readLine()) != null) {
            if (linea.trim().isEmpty()) {
                numeroLinea++;
                continue;
            }

            String[] partes = linea.split(",");
            if (partes.length != 5) {
                System.out.println("Linea ignorada por formato incorrecto: " + numeroLinea);
                numeroLinea++;
                continue;
            }

            try {
                long carnet = Long.parseLong(partes[0].trim());
                String nombre = partes[1].trim();
                String codigoCurso = partes[2].trim();
                String seccion = partes[3].trim();
                double nota = Double.parseDouble(partes[4].trim());

                alumnos.add(new Alumno(carnet, nombre, codigoCurso, seccion, nota));
            } catch (NumberFormatException e) {
                System.out.println("Linea ignorada por datos numericos incorrectos: " + numeroLinea);
            }
            numeroLinea++;
        }

        lector.close();
        return alumnos;
    }
}
