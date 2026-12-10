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

    
    
    public static HashMap<String, Double> preusHabitacions = new HashMap<>();
    public static HashMap<String, Double> preusServeis = new HashMap<>();
    public static HashMap<String, Integer> disponibilitat = new HashMap<>();
    
    public static int iva = 21;
    
    public static void main(String[] args) {
        
        System.out.println("TODO: implementa el menú i la resta de funcionalitats");
    
        Scanner sc = new Scanner(System.in);

        int opcio = 0;
        int iva = 21;
        int capacitatEstandard = 30;
        int capacitatSuite = 20;
        int capacitatDeluxe = 10;

        HashMap<String, Integer> disponibilitat = new HashMap<>(Map.of(
            "Estandar", 30,
            "Suite", 20,
            "Deluxe", 10
            ));

        HashMap<Integer, ArrayList> reserves = new HashMap<>();

        while (opcio == 0) {

            mostrarMenu();

            opcio = sc.nextInt();
            
            if (opcio < 1 || opcio > 6) {
                System.out.println("Opcio incorrecta, trie una opció vàlida: ");
                opcio = 0;
            } else if (opcio == 6) {
                System.out.println("Sortint del programa...");
                break;
            } else {
                System.out.println("Opció correcta");
            }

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
            "Estàndard", 30,
            "Suite", 20,
            "Deluxe", 10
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

    



    // TODO: implementa, com a mínim, aquestes funcions:
    //  inicialitzarPreus(), mostrarMenu(), gestionarOpcio(int),
    //  reservarHabitacio(), alliberarHabitacio(), consultarDisponibilitat(),
    //  obtindreReserva(), obtindreReservaPerTipus(), calcularPreuTotal(),
    //  generarCodiReserva()
}
