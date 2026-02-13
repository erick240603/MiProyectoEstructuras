package TrenLogistico;

import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class GestionLogistica {

    public static void main(String[] args) {
        LinkedList<Vagon> tren = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        tren.addFirst(new Vagon("Cereales", 30.5));
        tren.addLast(new Vagon("Minerales", 50.2));
        tren.addFirst(new Vagon("Maquinaria", 45.0));

        System.out.println("Estado inicial: " + tren);

        System.out.println("Insertando vagón de emergencia en la posición 1");
        tren.add(1, new Vagon("Equipo de emergencia", 10.0));

        System.out.println("Recorrido de INSPECCIÓN (Principio a Fin)");
        for (Vagon v : tren) {
            System.out.println("Inspeccionando: " + v);
        }

        System.out.println("Recorrido de INSPECCIÓN (Fin a Principio)");
        ListIterator<Vagon> it = tren.listIterator(tren.size());
        while (it.hasPrevious()) {
            System.out.println("Inspeccionando: " + it.previous());
        }

        System.out.println("Desenganchando extremos");
        if (!tren.isEmpty()) {
            Vagon frontal = tren.removeFirst();
            System.out.println("Eliminado frontal: " + frontal);
        }
        if (!tren.isEmpty()) {
            Vagon trasero = tren.removeLast();
            System.out.println("Eliminado trasero: " + trasero);
        }

        System.out.println("Formación final del tren: " + tren);
        sc.close();
    }
}
