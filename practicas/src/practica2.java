import java.util.Scanner;

public class practica2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texto = sc.nextLine();
        sc.close();
        int palabras = 0;
        int letras = 0;

        for (int i = 0; i < texto.length(); i++) {
            char actual = texto.charAt(i);

            if (Character.isLetter(actual)){
                letras++;
            }

            boolean esEspacio = Character.isWhitespace(actual);
            if (!esEspacio && (i == 0 || Character.isWhitespace(texto.charAt(i - 1)))){
                palabras++;
            }
        }
        System.out.println(palabras + ", " + letras);
    }
}
