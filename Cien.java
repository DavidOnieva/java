public class Cien {
    public static void main(String[] args) {

        int[][] A = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 1, 2, 3},
            {4, 5, 6, 7}
        };

        int[][] B = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 1, 2, 3},
            {4, 5, 6, 7}
        };

        int[][] C = new int[4][4];

        for (int fila = 0; fila < 4; fila++) {
            for (int columna = 0; columna < 4; columna++) {
                for (int k = 0; k < 4; k++) {
                    C[fila][columna] += A[fila][k] * B[k][columna];
                }
            }
        }

        System.out.println("Matriz resultante:");
        
        for (int fila = 0; fila < 4; fila++) {
            for (int columna = 0; columna < 4; columna++) {
                System.out.print(C[fila][columna] + "\t");
            }
            System.out.println("ñañi");
        }
        
    }
}

