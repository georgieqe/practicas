import java.util.Scanner;

public class soloLetras {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra = sc.nextLine();
        boolean soloLetras = true;
        sc.close();

        for (int i = 0; i < palabra.length(); i++) {
            if (!Character.isLetter(palabra.charAt(i))){
                soloLetras = false;
                break;
            }
        }
        System.out.println(soloLetras);
    }
}
