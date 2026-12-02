import java.util.Arrays;
import java.util.Scanner;

public class gestionBiblioteca {
    public static void mostrarLibros(String[] a, int[] ejemplares){
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i] + ": " + ejemplares[i] + " unidades");
        }
    }
    public static String buscarLibro(String[] a, String b){
        for (String s : a) {
            if (s.equalsIgnoreCase(b)){
                return "El libro " + b + " está disponible";
            }
        }
        return "No disponemos de " + b + " en estos momentos";
    }
    public static void prestarLibro(int posicion, int[] ejemplares, boolean[] disponibles){
        if (ejemplares[posicion] > 0 && disponibles[posicion]){
            System.out.println("Consiguiendo 1/" + ejemplares[posicion]);
            ejemplares[posicion] --;
            if (ejemplares[posicion] == 0){
                disponibles[posicion] = false;
            }
        }else {
            System.out.println("Lo sentimos, el ejemplar no está disponible para prestar");
        }

    }
    public static void devolverLibro(int posicion, int[] ejemplares, boolean[] disponibles){
        if (!disponibles[posicion]){
            disponibles[posicion] = true;
        }
        ejemplares[posicion]++;
    }
    public static int calcularDisponibles(int[] ejemplares){
        int unidades = Arrays.stream(ejemplares).sum();
        return unidades;
    }
    public static double calcularPorcentaje(int[] a, int[] total){
        int sumaEjemplaresTotales = Arrays.stream(total).sum();
        int sumaEjemplaresActuales = Arrays.stream(a).sum();
        double resultado = (double) sumaEjemplaresActuales / sumaEjemplaresTotales * 100.0;
        return resultado;
    }

    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String[] libros = {"El Hobbit", "Dune", "1984", "Fundación", "Drácula"};
        int[] ejemplares = {4, 2, 5, 3, 1};
        int[] copia = new int[ejemplares.length];
        System.arraycopy(ejemplares, 0, copia, 0, ejemplares.length);
        boolean[] disponibles = {true, true, true, true, true};
        mostrarLibros(libros, ejemplares);
        System.out.println("Introduzca el título del libro:");
        String busquedaLibro = sc.nextLine();
        buscarLibro(libros, busquedaLibro);
        System.out.println("Introducir posición del préstamo:");
        int posicionPrestar = sc.nextInt();
        prestarLibro(posicionPrestar, copia, disponibles);
        System.out.println("Posición del libro a devolver:");
        int posicionDevolver = sc.nextInt();
        devolverLibro(posicionDevolver, copia, disponibles);
        System.out.println("Cantidad de ejemplares disponibles " + (calcularDisponibles(copia)));
        System.out.println("Porcentaje de ejemplares disponibles " + calcularPorcentaje(copia, ejemplares));
    }
}
