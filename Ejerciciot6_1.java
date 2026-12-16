public class Ejerciciot6_1 {
public static void main(String[] args) {
System.out.println("Dado tirado al azar:");
int suma = 0;
for (int i = 1; i <= 3; i++){
    int dado = (int)(Math.random()*6) + 1; 
    System.out.println(dado);
    suma += dado;
}
System.out.println("La suma de los dados es: " + suma);
}
}