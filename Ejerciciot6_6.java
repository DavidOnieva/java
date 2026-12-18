
import java.util.Scanner;

public class Ejerciciot6_6 {
    public static void main(String[] args) {
        int numero = (int) (Math.random() * 100);
        boolean acertado = false;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.println("Introduce un número entre 0 y 100: ");
            int intento = sc.nextInt();
            if (intento == numero) {
                System.out.println("¡Has acertado!");
                acertado = true;
                break;
            } else if (intento < numero) {
                System.out.println("El número es mayor, te quedan " + (4 - i) + " intentos.");
            } else {
                System.out.println("El número es menor, te quedan " + (4 - i) + " intentos.");
            }
        }
        if (acertado == false) {
            System.out.println("¡Se han acabado los intentos!");
            System.out.println("El número era: " + numero);
        }
    sc.close();
    }
}
