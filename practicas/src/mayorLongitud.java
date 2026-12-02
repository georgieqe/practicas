import java.util.Scanner;

public class mayorLongitud {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabraLarga = "";
        for (int i = 0; i < 10; i++) {
            String palabra = sc.nextLine();
            palabra.trim();

            if (palabra.length() > palabraLarga.length()) {
                palabraLarga = palabra;
            }

        }
        System.out.println(palabraLarga);
        sc.close();
    }
}
