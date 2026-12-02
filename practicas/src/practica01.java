import java.util.Scanner;

public class practica01 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre = sc.nextLine();
        String nombreEspaciado = "";

        for (int i = 0; i < nombre.length(); i++) {
            nombreEspaciado += nombre.charAt(i) + " ";
        }

        System.out.println(nombreEspaciado);

    }
}


