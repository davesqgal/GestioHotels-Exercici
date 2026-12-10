package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.ArrayList;

public class GestioReservesHotel {

    static final int IVA = 21;
    static final int CAPACITAT_ESTANDARD = 30;
    static final int CAPACITAT_SUITE = 20;
    static final int CAPACITAT_DELUXE = 10;

    public static HashMap<String, Double> preusHabitacions = new HashMap<>();
    public static HashMap<String, Double> preusServeis = new HashMap<>();
    public static HashMap<String, Integer> disponibilitat = new HashMap<>();
    public static HashMap<Integer, ArrayList<String>> reserves = new HashMap<>();
    
    public static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {

        inicialitzarPreus();
        
        int opcio = 0;
    
        while (opcio != 6) {

            mostrarMenu();
            opcio = sc.nextInt();
            gestionarOpcio(opcio);
        }    
    }

    public static void inicialitzarPreus() {
        preusHabitacions.putAll(Map.of(
            "Estàndard", 50.0,
            "Suite", 100.0,
            "Deluxe", 150.0
        ));

        preusServeis.putAll(Map.of(
            "Esmorzar", 10.0,
            "Gimnàs", 15.0,
            "Spa", 20.0,
            "Piscina", 25.0
        ));

        disponibilitat.putAll(Map.of(
            "Estàndard", CAPACITAT_ESTANDARD,
            "Suite", CAPACITAT_SUITE,
            "Deluxe", CAPACITAT_DELUXE
        ));

    }

    public static void mostrarMenu() {
        System.out.println("===== Gestió de Reserves d'Hotel =====");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
        System.out.print("Seleccione una opció: ");
    }

    public static void gestionarOpcio(int opcio) {
        switch (opcio) {
            case 1:
                reservarHabitacio();
                break;
            case 2:
                alliberarHabitacio();
                break;
            case 3:
                consultarDisponibilitat();
                break;
            case 4:
                obtindreReserva();
                break;
            case 5:
                obtindreReservaPerTipus();
                break;
            case 6:
                System.out.println("Sortint del programa...");
                break;
            default:
                System.out.println("Opció incorrecta, trie una opció vàlida.");
            }
    }

    public static void reservarHabitacio() {
        System.out.println("Seleccione tipus d'habitació");
        System.out.println("1. Estàndard (50€)");
        System.out.println("2. Suite (100€)");
        System.out.println("3. Deluxe (150€)");
        System.out.println("0. Sortir");
        int opcio = sc.nextInt();
        String tipus;
        if (opcio == 0) {
            return;
        } else if (opcio == 1) {
            tipus = "Estàndard";
        } else if (opcio == 2) {
            tipus = "Suite";
        } else if (opcio == 3) {
            tipus = "Deluxe";
        } else {
            System.out.println("Opció invàlida. Trie una opció vàlida.");
            return;
        }

        if (disponibilitat.get(tipus) <= 0) {
            System.out.println("No queden habitacions disponibles");
            return;
        }

        ArrayList<String> serveis = new ArrayList<>();
        int opcioServei = -1;

        while (opcioServei != 0) {
            System.out.println("Vol afegit algun servei?");
            System.out.println("1. Esmorçar (10€)");
            System.out.println("2. Gimnàs (15€)");
            System.out.println("3. Spa (20€)");
            System.out.println("4. Piscina (25€)");
            System.out.println("0. Sortir");

            String nomServei = "";
            opcioServei = sc.nextInt();
            if (opcioServei == 1) {
                nomServei = "Esmorzar";
            } else if (opcioServei == 2) {
                nomServei = "Gimnàs";
            } else if (opcioServei == 3) {
                nomServei = "Spa";
            } else if (opcioServei == 4) {
                nomServei = "Piscina";
            } else if (opcioServei != 0) {
                System.out.println("Servei no vàlid");
            }

            if (!nomServei.isEmpty() && !serveis.contains(nomServei)) {
                serveis.add(nomServei);
            }
        }

        double preuTotal = calcularPreuTotal(tipus, serveis);
        int codi = generarCodiReserva();

        ArrayList<String> dadesReserva = new ArrayList <>();
        dadesReserva.add(tipus);
        dadesReserva.add(String.format("%.2f", preuTotal));
        dadesReserva.addAll(serveis);

        reserves.put(codi, dadesReserva);
        disponibilitat.put(tipus, disponibilitat.get(tipus) - 1);

        System.out.println("Reserva creada");
        System.out.println("Codi de reserva: " + codi);
        System.out.printf("Preu total. %.2f €&n", preuTotal);

    }

    public static void alliberarHabitacio() {
        System.out.print("Introdueix el codi de reserva (0 per a sortir): ");
        int codi = sc.nextInt();

        if (codi == 0) {
            return;
        }

        if (reserves.containsKey(codi)) {
            String tipus = reserves.get(codi).get(0);
            reserves.remove(codi);
            disponibilitat.put(tipus, disponibilitat.get(tipus) + 1);
            System.out.println("Habitacio alliberada.");
        } else {
            System.out.println("Codi de reserva no trobat.");
        }

    }

    public static void consultarDisponibilitat () {
        int lliuresEst = disponibilitat.get("Estàndard");
        int ocupadesEst = CAPACITAT_ESTANDARD - lliuresEst;

        int lliuresSuite = disponibilitat.get("Suite");
        int ocupadesSuite = CAPACITAT_SUITE - lliuresSuite;

        int lliuresDeluxe = disponibilitat.get("Deluxe");
        int ocupadesDeluxe = CAPACITAT_DELUXE - lliuresDeluxe;

        System.out.println("Estàndard: " + lliuresEst + " lliures, " + ocupadesEst + " ocupades."); 
        System.out.println("Suite: " + lliuresSuite + " lliures, " + ocupadesSuite + " ocupades."); 
        System.out.println("Deluxe: " + lliuresDeluxe + " lliures, " + ocupadesDeluxe + " ocupades."); 
    }

    public static void obtindreReserva () {
        System.out.println("Introdueix el codi de reserva: ");
        int codi = sc.nextInt();

        if (codi == 0) {
            return;
        }

        if (reserves.containsKey(codi)) {
            ArrayList<String> dades = reserves.get(codi);
            System.out.println("Codi de reserva: " + codi);
            System.out.println("Tipus d'habitació: " + dades.get(0));
            System.out.println("Preu total: " + dades.get(1) + " €");

            if (dades.size() > 2) {
                System.out.println("Serveis: " + dades.subList(2, dades.size()));
            } else {
                System.out.println("Serveis: Cap");
            }
        } else {
            System.out.println("Codi de reserva no trobat.");
        }
    }

    public static void obtindreReservaPerTipus () {
        System.out.println("De quies habitacions vol coneixer les reserves?");
        System.out.println("1. Estàndard");
        System.out.println("2. Suite");
        System.out.println("3. Deluxe");
        System.out.println("0. Sortir");
        int opcio = sc.nextInt();

        if (opcio == 0) {
            System.out.println("Opció incorrecta");
            return;
        }

        String tipusBuscat = "";
        if (opcio == 1) {
            tipusBuscat = "Estàndard";
        } else if (opcio == 2) {
            tipusBuscat = "Suite";
        } else if (opcio == 3) {
            tipusBuscat = "Deluxe";
        } else {
            return;
        }

        boolean trobada = false;

        for (Map.Entry<Integer, ArrayList<String>> entrada : reserves.entrySet()) {
            ArrayList<String> dades = entrada.getValue();
            if (dades.get(0).equals(tipusBuscat)) {
                trobada = true;
                System.out.println("Codi de reserva: " + entrada.getKey() + " - Preu total: " + dades.get(1) + "€");
                if (dades.size() > 2) {
                    System.out.println("Serveis: " + dades.subList(2, dades.size()));
                }
            }
        }
        if (!trobada) {
            System.out.println("No hi ha reserves d'aquest tipus.");
        }
    }

    public static double calcularPreuTotal (String tipusHabitacio, ArrayList<String> serveis) {
        double total = preusHabitacions.get(tipusHabitacio);
        for (String servei : serveis) {
            total += preusServeis.get(servei);
        }
        return total * (1 + IVA / 100.0);
    }

    public static int generarCodiReserva() {
        int codi;
        do {
            codi = (int) (Math.random() * 900) + 100;
        } while (reserves.containsKey(codi));
        return codi;
    }
    
    // TODO: implementa, com a mínim, aquestes funcions:
    //  inicialitzarPreus(), mostrarMenu(), gestionarOpcio(int),
    //  reservarHabitacio(), alliberarHabitacio(), consultarDisponibilitat(),
    //  obtindreReserva(), obtindreReservaPerTipus(), calcularPreuTotal(),
    //  generarCodiReserva()
    
}
