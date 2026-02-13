package AlmacenPinturas;

import java.util.Scanner;
import java.util.Stack;

public class GestionAlmacen {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<BotePintura> estante = new Stack<>();

        for (int i = 1; i <= 4; i++) {
            System.out.println("Ingresando bote #" + i);
            System.out.print("Color: ");
            String color = sc.nextLine();
            System.out.print("Marca: ");
            String marca = sc.nextLine();

            estante.push(new BotePintura(color, marca));
        }

        if (!estante.isEmpty()) {
            BotePintura proximo = estante.peek();
            System.out.println("PRÓXIMO A USAR: " + proximo.getColor());
            System.out.println("(Sigue en el estante, es el que está hasta arriba)");
        }

        System.out.println("Presionar enter para empezar a pintar");
        sc.nextLine();

        System.out.println("Vaciando el estante para pintar:");
        while (!estante.isEmpty()) {
            BotePintura boteActual = estante.pop();
            System.out.println("Pintando con el color: " + boteActual.getColor() + " [" + boteActual.getMarca() + "]");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
        }

        System.out.println("El estante está vacío. Todos los botes han sido utilizados.");
        sc.close();
    }
}
