package EjerciciosDeRepaso;

public class CalculadoraNotas {
    public static double calcularMedia(int... notas){
        if (notas.length > 0) {
            int suma = 0;
            for (int i = 0; i < notas.length; i++) {
                suma += notas[i];
            }
            return (double)suma / notas.length;
        }else{
            return 0;
        }
    }
    public static int notaMaxima(int... notas){
        int maxima = 0;
        for (int j : notas) {
            maxima = Math.max(j, maxima);
        }
        return maxima;
    }

    static void main(String[] args) {
        calcularMedia(7, 8, 5);
        calcularMedia(10, 4);
        int[] notas = {6,9, 3, 8, 7};
        System.out.println(calcularMedia(notas));
        System.out.println(notaMaxima(notas));
    }

}
