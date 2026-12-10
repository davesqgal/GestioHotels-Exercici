package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.ArrayList;

public class GestioReservesHotel {

    // TODO: constants del sistema
    //  - Capacitat inicial: Estàndard = 30, Suite = 20, Deluxe = 10
    //  - IVA = 21 (%)

    // TODO: estructures de dades (HashMap, ArrayList...) per a
    //  - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€
    //  - Preus serveis: Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€
    //  - Disponibilitat per tipus d'habitació
    //  - Reserves (clau = codi de reserva de 3 dígits)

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
            "Estandard", 50.0,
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
            "Estandard", CAPACITAT_ESTANDARD,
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
        
    }

    public static void alliberarHabitacio() {
        
    }

    public static void consultarDisponibilitat () {

    }

    public static void obtindreReserva () {

    }

    public static void obtindreReservaPerTipus () {

    }

    public static void calcularPreuTotal () {

    }

    public static void generarCodiReserva() {
        int codi;
        do {
            codi = (int) (Math.random() * 90000) + 10000;
        } while (reserves.containsKey(codi));
        return codi;
    }
    
    // TODO: implementa, com a mínim, aquestes funcions:
    //  inicialitzarPreus(), mostrarMenu(), gestionarOpcio(int),
    //  reservarHabitacio(), alliberarHabitacio(), consultarDisponibilitat(),
    //  obtindreReserva(), obtindreReservaPerTipus(), calcularPreuTotal(),
    //  generarCodiReserva()
    
}
