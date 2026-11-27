import java.util.Scanner;
public class Ejerciciot5_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la altura: ");
        int altura = Integer.parseInt(sc.nextLine());
        System.out.print("Introduce el carácter: ");
        String caracter = sc.nextLine();
        for (int fila = 1; fila <= altura; fila++) {
            for (int espacios = 1; espacios <= altura - fila; espacios++) {
                System.out.print(" ");
            }
            for (int columna = 1; columna <= (fila * 2) - 1; columna++) {
                if (columna == 1 || columna == (fila * 2) - 1 || fila == altura) {
                    System.out.print(caracter);
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
