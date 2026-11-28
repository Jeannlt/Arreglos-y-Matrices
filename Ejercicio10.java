/**
 * @author Jean Lucas Tituana Calderon
 */
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][5];
        int valor;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese el valor para Fila " + i + ", Columna " + j + ": ");
                valor = sc.nextInt();
                matriz[i][j] = valor + (i * j);
            }
        }

        System.out.println("\n--- Matriz modificada (3 x 5) ---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}
