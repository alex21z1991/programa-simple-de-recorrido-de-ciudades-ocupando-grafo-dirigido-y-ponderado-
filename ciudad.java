package grafos;

import java.util.*;

public class ciudad {

    public static void main(String[] args) {

        Map<String, List<arista_ciudad>> grafo = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        grafo.put("santiago", Arrays.asList(new arista_ciudad("iquique", 700), new arista_ciudad("arica", 800), new arista_ciudad("calama", 900)));

        grafo.put("arica", Arrays.asList(new arista_ciudad("iquique", 500)));

        grafo.put("iquique", Arrays.asList(new arista_ciudad("antofagasta", 500)));

        int opcion_menu = -1;

        while (opcion_menu != 0) {

            System.out.println("--------------------------------------------------");
            System.out.println("1) Ver recorridos de Santiago");
            System.out.println("2) Ver recorridos de otra ciudad");
            System.out.println("0) Salir");
            System.out.println("--------------------------------------------------");

            opcion_menu = sc.nextInt();
            sc.nextLine();

            if (opcion_menu == 1) {

                for (arista_ciudad camino : grafo.get("santiago")) {

                    System.out.println("---------------------------------------------");
                    System.out.println("Santiago hacia " + camino.Destino + "  Distancia: " + camino.recorrido);
                    System.out.println("---------------------------------------------");
                }

            } else if (opcion_menu == 2) {

                System.out.print("Ingrese nombre de la ciudad: ");
                String ciudad = sc.nextLine();

                if (grafo.containsKey(ciudad)) {

                    for (arista_ciudad camino : grafo.get(ciudad)) {

                        System.out.println("---------------------------------------------");
                        System.out.println(ciudad + " hacia " + camino.Destino + " | Distancia: " + camino.recorrido);
                        System.out.println("---------------------------------------------");
                    }

                } else {
                    System.out.println("Ciudad no encontrada en el grafo");
                }

            }

        }

    }
}
