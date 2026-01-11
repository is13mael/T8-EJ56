public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Número de filas: ");
        int filas = Integer.parseInt(System.console().readLine());

        System.out.print("Número de columnas: ");
        int columnas = Integer.parseInt(System.console().readLine());

        int[][] matriz = new int[filas][columnas];

        System.out.println("Introduce los valores de la matriz:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = Integer.parseInt(System.console().readLine());
            }
        }

        System.out.println("Matriz introducida:");
        Funciones.imprimirMatriz(matriz);

        int[] corteza = Funciones.corteza(matriz);

        System.out.println("Corteza del array:");
        Funciones.imprimirArray(corteza);

    }
}
