import java.util.Scanner;
public class Ejerciciot5_35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la altura: ");
        int h = Integer.parseInt(sc.nextLine());
        if (h < 3 || h % 2 == 0) {
            System.out.println("La altura debe ser un número impar mayor o igual a 3.");
        } else {
            for (int fila = 0; fila < h; fila++) {
                for (int columna = 0; columna < h; columna++) {
                    if (columna == fila || fila == h - 1 - columna) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
