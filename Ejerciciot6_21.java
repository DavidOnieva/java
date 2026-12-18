public class Ejerciciot6_21 {
    public static void main(String[] args) {
        String[] monedas = {"1 céntimo", "2 céntimos", "5 céntimos", "10 céntimos","20 céntimos", "50 céntimos", "1 euro", "2 euros"};
        String[] posiciones = {"cara", "cruz"};
        for (int i = 0; i < 5; i++) {
            int moneda = (int) (Math.random() * 8);
            int posicion = (int) (Math.random() * 2);
            System.out.println(monedas[moneda] + " - " + posiciones[posicion]);
        }
    }
}
