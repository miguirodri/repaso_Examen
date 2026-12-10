package Ejercicio_repasoExamen;
import java.util.Scanner;
public class ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("No se puede realizar la cuenta");
        } else {
            int contador = 1;

            while (contador <= n) {
                System.out.println(contador);
                contador++;
            }
        }
    }
}
