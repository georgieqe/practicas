package EjerciciosDeRepaso;

import java.util.Scanner;

public class TiendaVideojuegos {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Por favor, introduzca el nuevo producto (formato -> nombre|plataforma|precio|unidades):");
        String respuesta = sc.nextLine();

        int posicion = respuesta.indexOf('|');
        int posicion2 = respuesta.indexOf('|', posicion + 1);
        int posicion3 = respuesta.indexOf('|', posicion2 + 1);
        String juego = respuesta.substring(0, posicion);
        String plataforma = respuesta.substring(posicion + 1, posicion2);
        String precioString = respuesta.substring(posicion2 + 1, posicion3);
        String unidadesString = respuesta.substring(posicion3 + 1);

        juego.trim();
        plataforma.trim();
        precioString.trim();
        unidadesString.trim();

        boolean correcto = false;
        double precio = 0;
        int unidades = 0;

        do {
            try {
                precio = Double.parseDouble(precioString);
                unidades = Integer.parseInt(unidadesString);
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Valor introducido no válido en el campo 'precio' o 'unidades'");
                precioString = sc.nextLine();
                unidadesString = sc.nextLine();
            }
        }while(!correcto);

        int requisitos = 0;

        if (juego.length() <= 0){
            System.out.println("El campo juego está vacío");
        }else {
            System.out.println("Juego: " + juego);
            requisitos++;
        }
        if (!plataforma.equalsIgnoreCase("pc") && !plataforma.equalsIgnoreCase("ps5") && !plataforma.equalsIgnoreCase("xbox") && !plataforma.equalsIgnoreCase("switch")){
            System.out.println("Plataforma no válida");
        }else {
            System.out.println("Plataforma: " + plataforma);
            requisitos++;
        }
        if (precio <= 0){
            System.out.println("Precio no válido");
        }else {
            System.out.println("Precio: " + precio);
            requisitos++;
        }
        if (unidades <= 0){
            System.out.println("Unidades no válidas");
        }else{
            System.out.println("Unidades: " + unidades);
            requisitos++;
        }
        if (requisitos == 4){
            System.out.println("Valor total inventario: " + (precio * unidades));
        }

    }
}
