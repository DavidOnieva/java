import java.util.Scanner;
public class Ejerciciot5_40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la altura: ");
        int h = Integer.parseInt(sc.nextLine());
        if (h < 3 || h % 2 == 0) {
            System.out.println("La altura debe ser un número impar mayor o igual a 3.");
        } 
        else {
            for (int fila = 0; fila <= h / 2; fila++) {
                for (int espacios = 0; espacios < h / 2 - fila; espacios++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                if (fila > 0) {
                    for (int espacios = 0; espacios < fila * 2 - 1; espacios++) {
                        System.out.print(" ");
                    }
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int fila = h / 2 - 1; fila >= 0; fila--) {
                for (int espacios = 0; espacios < h / 2 - fila; espacios++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                if (fila > 0) {
                    for (int espacios = 0; espacios < fila * 2 - 1; espacios++) {
                        System.out.print(" ");
                    }
                    System.out.print("*");
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
