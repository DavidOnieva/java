import java.util.Scanner;
public class Ejerciciot6_24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número: ");
        String numero = sc.nextLine();
            Integer.parseInt(numero);
            int posicion = (int) (Math.random() * numero.length());
            System.out.println("El dígito elegido es: " + numero.charAt(posicion) + " y su posición es: " + posicion);
        }
    }

