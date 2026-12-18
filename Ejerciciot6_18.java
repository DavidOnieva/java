public class Ejerciciot6_18 {
    public static void main(String[] args) {
        String[] colores = {"rojo", "azul", "verde", "amarillo", "violeta", "naranja"};
        int color1 = (int) (Math.random() * 6);
        int color2 = (int) (Math.random() * 6);
        int color3 = (int) (Math.random() * 6);
        while (color2 == color1) {
            color2 = (int) (Math.random() * 6);
        }
        while (color3 == color1 || color3 == color2) {
            color3 = (int) (Math.random() * 6);
        }
        System.out.println("Dormitorio 1: " + colores[color1]);
        System.out.println("Dormitorio 2: " + colores[color2]);
        System.out.println("Dormitorio 3: " + colores[color3]);
    }
}
