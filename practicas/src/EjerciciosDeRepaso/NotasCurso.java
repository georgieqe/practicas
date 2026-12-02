package EjerciciosDeRepaso;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class NotasCurso {
    public static Random r = new Random();
    public static int[][] crearNotas(int alumnos, int notas){
        int[][] evaluacion = new int[alumnos][notas];
        for (int fila = 0; fila < evaluacion.length; fila++) {
            for (int columna = 0; columna < evaluacion[fila].length; columna++) {
                evaluacion[fila][columna] = r.nextInt(0, 11);
            }
        }
        return evaluacion;
    }
    public static void imprimirNotas(int[][] notas){
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Alumno "+ (1 + i) + ": ");
            for (int j : notas[i]) {
                System.out.printf("%6d", j);
            }
            System.out.println();
        }
    }
    public static double[] mediaPorAlumno(int[][] notas){
        double[] medias = new double[notas.length];
        for (int i = 0; i < notas.length; i++) {
            int suma = 0;
            for (int j : notas[i]) {
                suma += j;
            }
            medias[i] = (double) suma / notas[0 + i].length;
        }
        return medias;
    }
    public static int alumnoMejorMedia(double[] medias){
        int posicion = 0;
        double maximo = 0;
        for (int i = 0; i < medias.length; i++) {
            if(maximo < medias[i]){
                maximo = medias[i];
                posicion = i + 1;
            }
        }
        return posicion;
    }
    public static boolean existeMedia(double[] medias, double buscada){
        double[] copia = new double[medias.length];
        System.arraycopy(medias, 0, copia, 0, medias.length);
        Arrays.sort(copia);
        if (Arrays.binarySearch(copia, buscada) >= 0){
            return true;
        }
        return false;
    }
    public static void imprimirPorEvaluacion(int[][] notas){
        for (int columna = 0; columna < notas[0].length; columna++) {
            System.out.print(columna + 1 + " evaluación");
            for (int fila = 0; fila < notas.length; fila++) {
                System.out.printf("%6d", notas[fila][columna]);
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        int[][] notas = crearNotas(5, 3);
        imprimirNotas(notas);
        System.out.printf(Arrays.toString(mediaPorAlumno(notas)));
        System.out.println(alumnoMejorMedia(mediaPorAlumno(notas)));
        Scanner sc = new Scanner(System.in);
        double buscada = sc.nextDouble();
        if (existeMedia(mediaPorAlumno(notas), buscada)){
            System.out.println("La media corresponde a un alumno");
        }else {
            System.out.println("Ningún alumno, para bien o para mal, ha obtenido esa media");
        }
        imprimirPorEvaluacion(notas);
    }
}
