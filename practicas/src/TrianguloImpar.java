public class TrianguloImpar {
    static void main(String[] args) {
        String palabra = "informatica";
        palabra = palabra.toUpperCase();
        int centro = palabra.length() / 2;

        for (int nivel = 0; nivel <= centro; nivel++){
            StringBuilder linea = new StringBuilder();
            
            int espacios = (centro - nivel) * 2;
            for (int i = 0; i < espacios; i++) {
                linea.append(' ');
            }
            for (int n = centro - nivel; n <= centro + nivel ; n++) {
                linea.append(palabra.charAt(n));
                if (n < centro + nivel){
                    linea.append(' ');
                }
            }
            System.out.println(linea);
        }
        System.out.println();
    }
}
