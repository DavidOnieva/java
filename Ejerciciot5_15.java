import java.util.Scanner;
public class Ejerciciot5_15 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número real: ");
        int n = Integer.parseInt(sc.nextLine());
        System.out.print("Introduce el máximo exponente: ");
        int i = Integer.parseInt(sc.nextLine());
        int potencia = 1;
        for(int j = 1; j <= i; j++){
            potencia = potencia * n;
            System.out.println(n + " elevado a " + j + " = " + potencia);
        }
    }
}
