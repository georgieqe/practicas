package simulacroExamen;

import java.util.Scanner;

public class parking {
    static final char COCHE = 'c';
    static final char MOTO = 'm';
    static final char FURGONETA = 'f';
    static final int PRECIO_COCHE = 6;
    static final int PRECIO_MOTO = 4;
    static final int PRECIO_FURONETA = 8;
    static final double DESCUENTO = 0.70;

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        double recaudacion = 0;
        char vehiculo = ' ';
        double precio = 0;

        do {
            System.out.println("Tipo de vehículo (C/M/F) o FIN para salir del programa");
            String tipoVehiculo = sc.nextLine();
            tipoVehiculo = tipoVehiculo.trim();

            if (tipoVehiculo.equalsIgnoreCase("fin")){
                salir = true;
                System.out.println("Saliendo del programa...");
                break;

            }else {

                vehiculo = tipoVehiculo.charAt(0);

                if (vehiculo != COCHE && vehiculo != MOTO && vehiculo != FURGONETA) {

                    System.out.println("Vahículo no válido ");
                    break;

                }
            }

            System.out.println("Hora de entrada:");
            String entrada = sc.nextLine();

            String horaEntrada = entrada.substring(0, 2) + entrada.substring(3, 5);
            int horaEntradaNumero = Integer.parseInt(horaEntrada);



            System.out.println("Hora de salida:");
            String salida = sc.nextLine();

            String horaSalida = salida.substring(0, 2) + salida.substring(3, 5);
            int horaSalidaNumero = Integer.parseInt(horaSalida);

            int resta = horaSalidaNumero - horaEntradaNumero;


            System.out.println("¿Es residente (S/N)?");
            String residente = sc.nextLine();

            boolean respuesta = residente.equalsIgnoreCase("S") ? true : false;

            switch(vehiculo){

                case COCHE:
                    if (respuesta){
                        precio = resta * PRECIO_COCHE;
                        precio = (int) precio * DESCUENTO;
                        precio = Math.round(precio / 100.0);
                    }else {
                        precio = resta * PRECIO_COCHE;
                        precio = Math.round(precio / 100.0);
                    }
                    System.out.println(precio);
            }

        }while(!salir);

    }
}
