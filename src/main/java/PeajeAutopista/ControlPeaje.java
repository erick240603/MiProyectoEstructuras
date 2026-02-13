package PeajeAutopista;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ControlPeaje {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Vehiculo> filaPeaje = new LinkedList<>();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Registro del vehículo #" + i + ":");
            System.out.print("Ingrese la placa: ");
            String placa = sc.nextLine();
            System.out.print("Ingrese el modelo: ");
            String modelo = sc.nextLine();

            filaPeaje.add(new Vehiculo(placa, modelo));
        }

        if (!filaPeaje.isEmpty()) {
            Vehiculo alFrente = filaPeaje.peek();
            System.out.println("vehiculo en frente de caseta: " + alFrente.getPlaca());
        }

        int turno = 1;
        while (!filaPeaje.isEmpty()) {
            Vehiculo saliendo = filaPeaje.poll();
            System.out.println("Turno " + turno + ": Cobrando y dando salida a " + saliendo);
            turno++;

            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
            }
        }

        System.out.println("Carril despejado. No hay más vehículos en espera.");
        sc.close();
    }
}
