import java.util.Scanner;

public class sinEspacios {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena = sc.nextLine();
        sc.close();
        cadena.trim();
        String cadenaSinEspacios = "";

        for (int i = 0; i < cadena.length(); i++) {
            boolean esEspacio = Character.isWhitespace(cadena.charAt(i));
            if (!esEspacio){
                cadenaSinEspacios += cadena.charAt(i);
            }

        }
        System.out.println(cadenaSinEspacios);
    }
}
