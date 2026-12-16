import java.util.Scanner;
public class Ejerciciot5_10 {
    public static void main(String[] args) {
        int n = 0;
        int i = 0;
        int suma = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número positivo: ");
        n = Integer.parseInt(sc.nextLine());
        while (n >= 0) {
            suma += n;
            i++;
            n = Integer.parseInt(sc.nextLine());
        }
            if (i == 0) {
                System.out.println("No se puede calcular la media de 0 números.");
            } else {
            Double media = (double) suma / i;
            System.out.println("La media es: " + media);
        }
    }
}
