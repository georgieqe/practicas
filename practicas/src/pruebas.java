public class pruebas {
    static void main(String[] args) {
        int[][] inventario = {{1, 2, 3}, {1, 2, 3}, {1, 2, 3}};
        for (int i = inventario[0].length - 1; i >= inventario[0].length; i--) {
            System.out.print("Videojuego " + (i) + ": ");
            for (int j = inventario.length - 1; j >= inventario.length; j--) {
                System.out.printf("%3d", inventario[j][i]);
            }
            System.out.println();
        }
    }

}
