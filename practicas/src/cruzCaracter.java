public class cruzCaracter {
    static void main(String[] args) {
        char letra = 'o';
        int n = 5;

        for (int i = 0; i < n; i ++){
            for (int j = 0; j < n; j++) {
                if (i == n / 2){
                    System.out.print(letra + " ");
                } else if (j == n / 2) {
                    System.out.print(letra);
                }else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

}
