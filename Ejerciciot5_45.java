import java.util.Scanner;
public class Ejerciciot5_45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero: ");
        long n = Long.parseLong(sc.nextLine());
        System.out.print("Introduce la posición del dígito que quieres cambiar: ");
        int posicion = Integer.parseInt(sc.nextLine());
        System.out.print("Introduce el nuevo dígito: ");
        int nuevo = Integer.parseInt(sc.nextLine());
        long divisor = 1;
        long aux = n;
        while (aux >= 10) {
            aux /= 10;
            divisor *= 10;
        }
        for (int i = 1; i < posicion; i++) {
            divisor /= 10;
        }
        long cifra = (n / divisor) % 10;
        n = n - cifra * divisor + nuevo * divisor;
        System.out.println("El número nuevo es: " + n);
        sc.close();
    }
}
