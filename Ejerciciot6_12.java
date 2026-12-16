public class Ejerciciot6_12 {
    public static void main(String[] args) {

        for (int fila = 0; fila < 50; fila++) {
            for (int columna = 0; columna < 100; columna++) {
                int numero = (int) (Math.random() * 95) + 32;
                System.out.print((char) numero);
            }
            System.out.println();
        }
    }
}
