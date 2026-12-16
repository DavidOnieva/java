import java.util.Scanner;
public class Examen2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print("Introduce un numero entero mayor que 100");
        if (n > 100){
            for ( int i = 0; i <= n; i++ ) {
            int n2 = (n%2) +1;
            System.out.print(n2);
        }
        }
        else {
            System.out.print("Ese numero no es valido");
        }
        


    }
}
