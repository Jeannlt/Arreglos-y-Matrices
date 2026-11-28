/**
 * @author Jean Lucas Tituana Calderon
 */
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[12];
        int valor;

        for (int i = 0; i < 12; i++) {
            do {
                System.out.print("Ingrese un número positivo para la posición " + i + ": ");
                valor = sc.nextInt();
                if (valor <= 0) {
                    System.out.println("Error: debe ingresar un número mayor que 0.");
                }
            } while (valor <= 0);

            numeros[i] = valor + i;
        }

        System.out.println("\n--- Arreglo modificado ---");
        for (int i = 0; i < 12; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }

        sc.close();
    }
}
