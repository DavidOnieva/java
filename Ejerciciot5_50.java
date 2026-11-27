
import java.util.Scanner;
public class Ejerciciot5_50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduzca la altura (5 como mínimo): ");
        int h = Integer.parseInt(sc.nextLine());
        System.out.print("Introduzca el número de espacios entre los números (1 como mínimo): ");
        int espacios = Integer.parseInt(sc.nextLine());
        if (h < 5 || espacios < 1) {
            System.out.println("Error en los datos.");
        } else {
            for (int fila = 0; fila < h; fila++) {
                for (int columna = 0; columna < 9 + 2 * espacios; columna++) {
                    if (columna == 0) {
                        System.out.print("*");
                    }
                    else if (columna <= espacios) {
                        System.out.print(" ");
                    }
                    else if (columna > espacios && columna <= 4 + espacios) {
                        int c = columna - (espacios + 1);
                        if (fila == 0 || fila == 2 || fila == h - 1 ||
                                (c == 0 && fila > 0 && fila < 2) ||
                                (c == 3 && fila > 2 && fila < h - 1)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    else if (columna <= 4 + 2 * espacios) {
                        System.out.print(" ");
                    }
                    else {
                        int c = columna - (5 + 2 * espacios);
                        if (fila == 0 || fila == 2 || fila == h - 1 ||
                                (c == 0 && fila > 0 && fila < 2) ||
                                (c == 3 && fila > 2 && fila < h - 1)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
