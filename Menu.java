import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        while (opcion != 4) {
            System.out.flush();
            System.out.println("----- MENÚ -----");
            System.out.println("1. Saludar");
            System.out.println("2. Sumar");
            System.out.println("3. Despedirse");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = Integer.parseInt(sc.nextLine());
            while (opcion == 1) {
                System.out.println("¡Hola!");
                opcion = 0;
            }
            while (opcion == 2) {
                System.out.print("Introduce un número: ");
                int num1 = Integer.parseInt(sc.nextLine());
                System.out.print("Introduce otro número: ");
                int num2 = Integer.parseInt(sc.nextLine());
                System.out.println("Resultado: " + (num1 + num2));
                opcion = 0;
            }
            while (opcion == 3) {
                System.out.println("¡Hasta luego!");
                opcion = 0;
            }
        }
        System.out.println("Fin del programa.");
        sc.close();
    }
}