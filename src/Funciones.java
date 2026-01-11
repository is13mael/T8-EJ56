public class Funciones {
    public static int[] corteza(int[][] n) {
        int filas = n.length;
        int columnas = n[0].length;

        int tamaño = (columnas * 2) + (filas * 2) - 4;
        int[] resultado = new int[tamaño];

        int k = 0;

        // fila superior
        for (int j = 0; j < columnas; j++) {
            resultado[k++] = n[0][j];
        }

        // columna derecha
        for (int i = 1; i < filas; i++) {
            resultado[k++] = n[i][columnas - 1];
        }

        // fila inferior
        for (int j = columnas - 2; j >= 0; j--) {
            resultado[k++] = n[filas - 1][j];
        }

        // columna izquierda
        for (int i = filas - 2; i > 0; i--) {
            resultado[k++] = n[i][0];
        }
        return resultado;
    }

    public static void imprimirArray(int[] array) {
        System.out.print("{ ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1)
                System.out.print(", ");
        }
        System.out.println(" }");
    }

    public static void imprimirMatriz(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }

    }
}
