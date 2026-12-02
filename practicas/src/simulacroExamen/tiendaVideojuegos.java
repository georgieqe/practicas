package simulacroExamen;

import java.util.Arrays;
import java.util.Scanner;

import static java.util.Arrays.binarySearch;

public class tiendaVideojuegos {
    public static void mostrarInventario(String[] a, double[] b, int[] c){
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i] + " - " + b[i] + " - Stock: " + c[i]);
        }
    }
    public static int buscarJuego(String d, String[] e){
        for (int i = 0; i < e.length; i++) {
            if (d.equalsIgnoreCase(e[i])) {
                return i;
            }
        }
        return -1;
    }
    static int[] reponer(int[] stock, int pos, int cant){
        stock[pos] += cant;
        return stock;
    }

    public static void valorInventario(String[] a, double[] b, int[] c){
        double valorTotal = 0.00;
        for (int i = 0; i < a.length; i++) {
                valorTotal += c[i] * b[i];
        }
        System.out.println(valorTotal);
    }

    public static void ordenAlfabetico(String[] a){
        String[] copia = new String[a.length];
        System.arraycopy(a, 0, copia, 0, a.length);
        Arrays.sort(copia);
        System.out.println(Arrays.toString(copia));
    }

    public static String buscar(String a, String[] b){
        for (int i = 0; i < b.length; i++) {
            if (b[i].equalsIgnoreCase(a)){
                return b[i] + " se encuentra en nuestra base de datos";
            }
        }
        return "Lo sentimos :(, pero " + "\"" + a + "\"" + " no consta en nuestra base de datos";
    }

    public static void buscar(int a, String[] b){
        for (int i = 0; i < b.length; i++) {
            if (a == i){
                System.out.println("La posicion " + (i + 1) + " es " + b[i]);
            }
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] juegos = {"Stardew Valley", "Minecraft", "Pokemon negro", "Mario Kart", "Animal Crossing", "Mario Bros"};
        double[] precio = {19.99, 13.99, 14.99, 19.50, 9.99, 9.99};
        int[] stock = {12, 5, 8, 3, 15, 7};

        valorInventario(juegos, precio, stock);
        reponer(stock, 3, 3);
        System.out.println(Arrays.toString(stock));
        ordenAlfabetico(juegos);
        System.out.println("Introduzca el título de juego a buscar:");
        System.out.println(buscar(sc.nextLine(), juegos));
        System.out.println("Introduzca el numero de índice de juego:");
        buscar(sc.nextInt() - 1, juegos);
    }

}
