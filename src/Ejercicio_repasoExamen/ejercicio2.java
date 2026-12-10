package Ejercicio_repasoExamen;
import java.util.Scanner;
public class ejercicio2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Introduce tu edad: ");
            int edad = sc.nextInt();

            System.out.print("Introduce el precio: ");
            double precio = sc.nextDouble();

            double precioFinal;

            if (edad < 12) {
                precioFinal = precio * 0.50;
            } else if (edad >= 65) {
                precioFinal = precio * 0.70;
            } else {
                precioFinal = precio;
            }

            System.out.printf("Precio final: %.2f euros%n", precioFinal);
        }
    }

