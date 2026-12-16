public class Ejerciciot6_3 {
    public static void main(String[] args) {

        String[] palos = {"oros", "copas", "espadas", "bastos"};
        String[] cartas = {"2", "3", "4", "5", "6", "7", "sota", "caballo", "rey", "as"};

        int numero = (int) (Math.random() * 10);
        int palo = (int) (Math.random() * 4);

        System.out.println("La carta es: " + cartas[numero] + " de " + palos[palo]);
    }
}
