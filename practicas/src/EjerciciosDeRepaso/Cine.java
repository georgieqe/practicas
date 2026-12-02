package EjerciciosDeRepaso;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Cine {
    public static Random random = new Random();
    public static int[][] crearRecaudacion(int salas, int sesiones){
        int[][] recaudacion = new int[salas][sesiones];
        for (int i = 0; i < recaudacion.length; i++) {
            for (int j = 0; j < recaudacion[i].length; j++) {
                recaudacion[i][j] = random.nextInt(100, 1501);
            }
        }
        return recaudacion;
    }
    public static void imprimirRecaudacion(int[][] recaudacion){
        for (int i = 0; i < recaudacion.length; i++) {
            System.out.print("Sala " + i);
            for (int j : recaudacion[i]) {
                System.out.printf("%6d", j);
            }
            System.out.println();
        }
    }
    public static int[] totalPorSala(int[][] recaudacion){
        int[] recaudacionSala = new int[recaudacion.length];
        for (int i = 0; i < recaudacion.length; i++) {
            int suma = 0;
            for (int j : recaudacion[i]) {
                suma += j;
            }
            recaudacionSala[i] = suma;
        }
        return recaudacionSala;
    }
    public static int salaMenorRecaudacion(int[] totales){
        int posicion = 0;
        int menor = 0;
        for (int i = 0; i < totales.length; i++) {
            if (i == 0){
                menor = totales[i];
                posicion = i;
            }else if (menor > totales[i]){
                menor = totales[i];
                posicion = i;
            }
        }
        return posicion;
    }
    public static int[] ordenarTotales(int[] totales){
        int[] copia = new int[totales.length];
        System.arraycopy(totales, 0, copia, 0, totales.length);
        Arrays.sort(copia);
        return copia;
    }
    public static int buscarRecaudacion(int[] totalesOrdenados, int buscada){
        int[] copia = new int[totalesOrdenados.length];
        System.arraycopy(totalesOrdenados, 0, copia, 0, totalesOrdenados.length);
        Arrays.sort(copia);
        return Arrays.binarySearch(totalesOrdenados, buscada);
    }
    public static void imprimirSesionesInverso(int[][] recaudacion){
        for (int i = recaudacion[0].length - 1; i >= 0; i--) {
            System.out.print("Sesion " + i + ":");
            for (int j = 0; j < recaudacion.length; j++) {
                System.out.printf("%6d", recaudacion[j][i]);
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        int[][] recaudacion = crearRecaudacion(5,4);
        imprimirRecaudacion(recaudacion);
        System.out.println(Arrays.toString(totalPorSala(recaudacion)));
        System.out.println(salaMenorRecaudacion(totalPorSala(recaudacion)));
        System.out.println(Arrays.toString(ordenarTotales(totalPorSala(recaudacion))));;
        Scanner sc = new Scanner(System.in);
        int buscada = sc.nextInt();
        int busqueda = buscarRecaudacion(ordenarTotales(totalPorSala(recaudacion)), buscada);
        if (busqueda < 0){
            System.out.println(busqueda + ", no se encontró el numero");
        }else {
            System.out.println(busqueda + " es la posicion del numero");
        }
        imprimirSesionesInverso(recaudacion);
    }
}

