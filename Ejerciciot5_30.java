import java.util.Scanner;
public class Ejerciciot5_30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un día de la semana y una hora: ");
        int d1 = Integer.parseInt(sc.nextLine());
        int h1 = Integer.parseInt(sc.nextLine());
        System.out.println("Introduce otro día de la semana y una hora: ");
        int d2 = Integer.parseInt(sc.nextLine());
        int h2 = Integer.parseInt(sc.nextLine());
        int totalHoras = 0;
        if (d1 < 1 || d1 > 7 || d2 < 1 || d2 > 7 || h1 < 0 || h1 > 23 || h2 < 0 || h2 > 23) {
            System.out.println("Día u hora no válida");
            }
        else if (d1 == d2) {
            totalHoras = h2 - h1;
        } else if (d1 < d2) {
            totalHoras = (24 - h1) + (d2 - d1 - 1) * 24 + h2;
        } else {
            totalHoras = (24 - h1) + (7 - d1 + d2 - 1) * 24 + h2;
        }
        System.out.println("El total de horas transcurridas es: " + totalHoras);
    }
}
