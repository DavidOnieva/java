import java.util.Scanner;

public class Ejerciciot4_18 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número de máximo 5 cifras: ");
        int n = Integer.parseInt(sc.nextLine());
        if (n < 10){
            System.out.println("La primera cifra es: " + n);
        }
        else if (n < 100){
            System.out.println("La primera cifra es: " + n / 10);
        }
        else if (n < 1000){
            System.out.println("La primera cifra es: " + n / 100);
        }
        else if (n < 10000){
            System.out.println("La primera cifra es: " + n / 1000);
        }
        else if (n < 100000){
            System.out.println("La primera cifra es: " + n / 10000);
        }
        else {
            System.out.println("El número introducido no es válido.");
        }
    }
}