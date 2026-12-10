package Ejercicio_repasoExamen;
import java.util.Scanner;
public class ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un numero del 1 al 10: ");
        int n = sc.nextInt();

        if (n < 1 || n > 10) {
            System.out.println("Numero fuera de rango");
        } else {
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }
        }
    }
}
