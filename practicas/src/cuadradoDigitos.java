public class cuadradoDigitos {
    static void main(String[] args) {
        int n = 3;
        int m = 2;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == 0 || i == 5 - 1){
                    if (j % 2 == 0){
                        System.out.print(n + " ");
                    }else {
                        System.out.print(m + " ");
                    }

                } else if (j == 0 || j == 5 - 1) {
                    if (i % 2 == 0){
                        System.out.print(n + " ");
                    } else {
                        System.out.print(m + " ");
                    }
                }else {
                    System.out.print("  ");
                }


            }
            System.out.println();
        }

    }
}
