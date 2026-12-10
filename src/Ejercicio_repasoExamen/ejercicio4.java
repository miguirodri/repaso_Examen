package Ejercicio_repasoExamen;
import java.util.Scanner;
public class ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce N: ");
        int n = sc.nextInt();

        int suma = 0;

        if (n < 0) {
            System.out.println("Numero no valido");
        } else {
            for (int i = 1; i <= n; i++) {
                suma += i;
            }

            System.out.println("La suma es: " + suma);
        }
    }
}
