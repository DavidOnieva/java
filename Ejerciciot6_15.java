public class Ejerciciot6_15 {
        public static void main(String[] args) {
        String[] notas = {"do", "re", "mi", "fa", "sol", "la", "si"};
        int cantidad = ((int) (Math.random() * 7) + 1) * 4;
        int primera = (int) (Math.random() * 7);
        for (int i = 0; i < cantidad; i++) {
            if (i == 0) {
                System.out.print(notas[primera] + " ");
            } else if (i == cantidad - 1) {
                System.out.print(notas[primera]);
            } else {
                int aleatorio = (int) (Math.random() * 7);
                System.out.print(notas[aleatorio] + " ");
            }
            if ((i + 1) % 4 == 0) {
                if (i == cantidad - 1) {
                    System.out.print("||");
                } else {
                    System.out.print("| ");
                }
            }
        }
    }
}
