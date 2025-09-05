//Integrantes:
//- Rivarola, Agustin Emanuel (N°9)
//- Torres Gil, Bianca Guadalupe (N°10)
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class main {
    public static void main(String[] args) {
        int[] datos = new int[500000];  // Arreglo con 500.000 números
        System.out.println("Generando datos...");

        // Generar números aleatorios entre 1 y 100
        for (int i = 0; i < datos.length; i++) {
            datos[i] = (int)(Math.random() * 100) + 1;
        }

        // Guardar datos originales (sin ordenar) en archivo .txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("datos.txt"))) {
            for (int num : datos) {
                writer.write(num + "\n");
            }
            System.out.println("Archivo creado: datos.txt (datos desordenados)");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }

        // Medir tiempo de ordenamiento burbuja
        System.out.println("Ordenando con burbuja...");
        long inicio = System.currentTimeMillis();

        // Ordenamiento burbuja
        for (int i = 0; i < datos.length - 1; i++) {
            for (int j = 0; j < datos.length - i - 1; j++) {
                if (datos[j] > datos[j + 1]) {
                    int temp = datos[j];
                    datos[j] = datos[j + 1];
                    datos[j + 1] = temp;
                }
            }
        }

        long fin = System.currentTimeMillis();
        double tiempoMinutos = (fin - inicio) / (1000.0 * 60.0);

        System.out.println("Ordenamiento completado.");
        System.out.printf("Tiempo total: %.3f minutos%n", tiempoMinutos);

        // Guardar datos ya ordenados en otro archivo .txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("datos_ordenados.txt"))) {
            for (int num : datos) {
                writer.write(num + "\n");
            }
            System.out.println("Archivo creado: datos_ordenados.txt (datos ordenados)");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }
    }
}
