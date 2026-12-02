import java.util.Scanner;

public class palindromo {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra = sc.nextLine();
        boolean palindromo = false;
        for (int i = 0; i < palabra.length(); i++) {
            for (int j = i + 1; j <palabra.length() ; j++) {
                if (palabra.charAt(i) == palabra.charAt(j)){
                    palindromo = true;
                }
            }

        }
        System.out.println(palindromo);
    }
}
