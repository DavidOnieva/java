import java.util.Scanner;
public class Ejerciciot5_25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número: ");
        int n = Integer.parseInt(sc.nextLine());
        int resto = 0;
        while(n > 0){
            resto = n % 10;
            System.out.print(resto);
            n = n / 10;
        }
    }
}
