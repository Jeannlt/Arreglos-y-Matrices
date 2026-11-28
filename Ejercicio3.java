/**
 * @author Jean Lucas Tituana Calderon
 */
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[15];
        int mayor, menor;
        int posMayor = 0, posMenor = 0;

        for (int i = 0; i < 15; i++) {
            System.out.print("Ingrese el número entero para la posición " + i + ": ");
            numeros[i] = sc.nextInt();
        }

        mayor = numeros[0];
        menor = numeros[0];

        for (int i = 1; i < 15; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posMayor = i;
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
                posMenor = i;
            }
        }

        System.out.println("\n--- Resultados ---");
        System.out.println("Número mayor: " + mayor + " (Posición: " + posMayor + ")");
        System.out.println("Número menor: " + menor + " (Posición: " + posMenor + ")");

        sc.close();
    }
}
