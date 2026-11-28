/**
 * @author Jean Lucas Tituana Calderon
 */
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] numeros = new double[10];
        double suma = 0;
        double promedio;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el número real #" + (i + 1) + ": ");
            numeros[i] = sc.nextDouble();
            suma += numeros[i];
        }

        promedio = suma / 10;

        System.out.println("\n--- Resultados ---");
        System.out.printf("Suma total: %.2f%n", suma);
        System.out.printf("Promedio: %.2f%n", promedio);

        sc.close();
    }
}
