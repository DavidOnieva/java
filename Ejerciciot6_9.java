
public class Ejerciciot6_9 {
    public static void main(String[] args) {
        int numero = 0;
        int intento = 0;
        while (numero != 24){
        numero = (int) (Math.random() * 51)*2;
        intento += 1;
        }            
    System.out.println("Intentos: " + intento);
    }
}