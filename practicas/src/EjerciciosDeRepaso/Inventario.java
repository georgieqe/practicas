package EjerciciosDeRepaso;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Inventario {
    public static Random random = new Random();

    //crear matriz
    public static int[][] crearInventario(int almacenes, int juegos){
        int[][] inventario = new int[almacenes][juegos];
        for (int i = 0; i < inventario.length; i++) {
            for (int j = 0; j < inventario[i].length; j++) {
                inventario[i][j] = random.nextInt(0, 51);
            }
        }
        return inventario;
    }
    //imprimir las matrices creadas
    public static void imprimirInventario(int[][] inventario){
        for (int i = 0; i < inventario.length; i++) {
            System.out.print("Almacén " + i + ": ");
            for (int j : inventario[i]) {
                System.out.printf("%3d", j);
            }
            System.out.println();
        }
    }
    //calcular el total por cada columna en vez de por fila
    public static int[] totalPorJuego(int[][] inventario){
        int[] total = new int[inventario[0].length];
        for (int i = 0; i < inventario[0].length; i++) {
            int suma = 0;
            for (int j = 0; j < inventario.length; j++) {
                suma += inventario[j][i];
            }
            total[i] = suma;
        }
        return total;
    }
    //calcular el que mayor cantidad tiene
    public static int juegosConMasUnidades(int[] totales){
        int indice = 0;
        int maximo = 0;
        for (int i = 0; i < totales.length; i++) {
            if (maximo < totales[i]){
                maximo = totales[i];
                indice = i;
            }
        }
        return indice;
    }
    //buscar con binarySearch si la cantidad buscada existe
    //DEVUELVE -1 CUANDO NO LA ENCUENTRA, NO TRUE O FALSE
    public static boolean buscarTotal(int[] totales, int cantidad){
        int[] copia = new int[totales.length];
        System.arraycopy(totales, 0, copia, 0, totales.length);
        Arrays.sort(copia);
        if (Arrays.binarySearch(copia, cantidad) >= 0){
            return true;
        }
        return false;
    }
    //imprimer las columnas en vez de las filas
    public static void imprimirPorJuego(int[][] inventario){
        for (int i = 0; i < inventario[0].length; i++) {
            System.out.print("Videojuego " + (i) + ": ");
            for (int j = 0; j < inventario.length; j++) {
                System.out.printf("%3d", inventario[j][i]);
            }
            System.out.println();
        }
    }
    //imprime por columnas de forma inversa, de derecha a izquierda
    public static void imprimirPorJuegoInverso(int[][] inventario){
        for (int i = inventario[0].length - 1; i >= 0; i--) {
            System.out.print("Videojuego " + (i) + ": ");
            for (int j = 0; j < inventario.length; j++) {
                System.out.printf("%3d", inventario[j][i]);
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        int[][] inventario = crearInventario(4, 5); //Creacion de la matriz
        imprimirInventario(inventario); //Imprimimos la matriz generada con un public static Random
        System.out.println(Arrays.toString(totalPorJuego(inventario))); //Transformamos el array de totalPorJuego a String para poder leerlo
        System.out.println(juegosConMasUnidades(totalPorJuego(inventario))); //Imprimimos el juego con más unidades invocando el anterior metodo y combinandolo con otro
        Scanner sc = new Scanner(System.in);
        int totalUnidades = sc.nextInt(); //Pedimos la cantidad para buscar en el array
        if (buscarTotal(totalPorJuego(inventario), totalUnidades)){ //pedimos que compruebe si TRUE O FALSE con el metodo buscarTotal
            System.out.println("La cantidad introducida corresponde a uno de nuestros almacenes"); //Imprime si TRUE
        }else{
            System.out.println("Ninguno de nuestros almacenes contiene la cantidad introducida de ninguna copia"); //Imprime si FALSE
        }
        imprimirPorJuego(inventario); //Imprime el inventario por columnas
        imprimirPorJuegoInverso(inventario); //Imprime el inventario por columnas inversamente
    }
}
