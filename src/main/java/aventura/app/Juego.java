package aventura.app;

import aventura.utils.MiEntradaSalida;

import java.util.Locale;
import java.util.Scanner;

/**
 * Clase principal del juego "Tu Propia Aventura".
 * Esqueleto para la Misión 1 (UD1-UD3).
 * VUESTRO TRABAJO es rellenar todos los TODO
 */
public class Juego {

    // --- NÚCLEO: Definición de Datos (FASE 1) ---
    // Esta parte os la damos HECHA. Es el "contrato" del núcleo.

    private static String descripcionJuego = "La nave perdio la conexion con LA TIERRA, los motores estaban fallando y el oxigeno se estaba agotando. " +
            "Pero algo pasó , cuando estabas viajando con tu equipo explorando una galaxia desconocida ,se escucho una fuerte explosion y todo se volvio negro , cuando abriste los ojos y tu equipo habia desaparecido , las alarmas sonaron avisando de los problemas que habia en la nave ." +
            "Resuelve acertijos , agarra objetos clave y resuelve acertijos . ¿Conseguiras escapar sano y salvo?";

    // El mapa de habitaciones.
    // TODO: (Skin) ¡Rellenad esto con vuestras descripciones!
    private static String[] habitaciones = {
            "Estás en la sala de control de la nave. Hay una puerta a la DERECHA.",  // Posición 0
            "Estás en el pasillo principal de la nave. Hay puertas a la DERECHA y a la IZQUIERDA.", // Posición 1
            "Estás en la sala de escape. La puerta de emergencia está bloqueada y necesitas encontrar el código para abrirla.", // Posición 2
            // Borra las habitaciones y escribe las tuyas
    };

    // Los objetos que hay en cada habitación.
    // TODO: (Skin) Rellenad esto con vuestros objetos
    private static String[][] objetosMapa = {
            {"bombona de oxigeno","linterna" },           // Objetos en Habitación 0
            {"llave inglesa" ,"tarjeta de acceso"},           // Objetos en Habitación 1
            {"botiquin", "codigo de seguridad"},      // Objetos en Habitación 2
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];

    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación

    // --- FIN DE LA DEFINICIÓN DE DATOS ---


    public static void main(String[] args) {
        // Puedes utilizar la clase MiEntradaSalida, que viviría en el paquete io
        Scanner scanner = new Scanner(System.in);
        boolean jugando = true;

        System.out.println("¡Bienvenido a 'TU PROPIA AVENTURA'!");
        System.out.println("------------------------------------------");

        // TODO 1a: Muestra la descripción general del juego

        // TODO 1b: Muestra la descripción de la primera habitación
        // Pista: System.out.println(habitaciones[...]);
        System.out.println(habitaciones[habitacionActual]);

        // TODO 2: Iniciar el bucle principal del juego (game loop)
        while (jugando) {
            // TODO 3: Leer el comando del usuario por teclado
            System.out.print("Introduce un comando");
            System.out.print("\n> ");
            //String comando = ...;
            String comandoIntroducido = scanner.nextLine().toLowerCase(Locale.ROOT).trim();
            /*
            TODO 4: Crear un 'switch' o una estructura 'if-else if'
             para procesar el 'comando' del usuario.
             Debe gestionar como mínimo: "ayuda", "mirar", "inventario",
             "ir derecha", "ir izquierda", "coger [objeto]" y "salir".
             */
            switch (comandoIntroducido){
                case "ayuda" -> funcionAyuda();
                case "ir" -> funcionIr(scanner);
                case "coger" -> funcionCogerObjeto(scanner);
                case "mirar" -> funcionMirar();
                case "inventario" -> funcionInventario();
                case "salir" -> jugando = !funcionSalir();
                default -> System.out.println("Comando no reconocido. Escribe 'ayuda' para ver los comandos.");
            }



        }

        scanner.close();
    }
    private static void funcionIr(Scanner scanner) {
        System.out.print("¿A dónde quieres ir?");
        System.out.print("\n> ");
        String dirIntro = scanner.nextLine().toLowerCase(Locale.ROOT).trim();

        if (dirIntro.equals("izquierda") && habitacionActual > 0) {
            habitacionActual--;
            System.out.println("Te has movido a la izquierda: " + habitaciones[habitacionActual]);
        } else if (dirIntro.equals("derecha") && habitacionActual < habitaciones.length - 1) {
            habitacionActual++;
            System.out.println("Te has movido a la derecha: " + habitaciones[habitacionActual]);
        } else {
            System.out.println("No puedes ir ahí");
        }
    }

    private static void funcionCogerObjeto(Scanner scanner) {
        boolean hayObjeto = false;

        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
            if (objetosMapa[habitacionActual][i] != null) {
                hayObjeto = true;
                break;
            }
        }

        if (!hayObjeto) {
            System.out.println("En esta sala no hay objetos");
            return;
        }

        System.out.print("¿Qué objeto quieres coger?\n -");
        MiEntradaSalida.imprimirNoNulos(objetosMapa[habitacionActual]);
        System.out.print("\n> ");
        String objetoPedido = scanner.nextLine().toLowerCase(Locale.ROOT).trim();

        int indiceObjeto = -1;
        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
            if (objetosMapa[habitacionActual][i] != null && objetosMapa[habitacionActual][i].equals(objetoPedido)) {
                indiceObjeto = i;
                break;
            }
        }

        if (indiceObjeto == -1) {
            System.out.println("Ese objeto no está aquí.");
            return;
        }

        for (int j = 0; j < inventario.length; j++) {
            if (inventario[j] == null) {
                inventario[j] = objetoPedido;
                objetosMapa[habitacionActual][indiceObjeto] = null;
                System.out.println("Has cogido: " + objetoPedido);
                System.out.print("Inventario:");
                MiEntradaSalida.imprimirNoNulos(inventario);
                System.out.println(" ");
                return;
            }
        }

        System.out.println("No tienes espacio en el inventario.");
    }

    private static boolean funcionSalir() {
        if (habitacionActual != 2) {
            System.out.println("Para salir tienes que estar en la sala de escape (ULTIMA SALA) y tener el codigo para abrir la puerta");
            return false;
        }

        boolean tieneLlave = false;
        for (String s : inventario) {
            if ("codigo de seguridad".equals(s)) {
                tieneLlave = true;
                break;
            }
        }

        if (tieneLlave) {
            System.out.println("Sacas el codigo de tu mochila y abres la puerta y huyes es una pequeña nave de rescate");
            return true;
        }

        System.out.println("Necesitas el codigo de 4 numeros para abir la puerta");
        return false;
    }

    private static void funcionAyuda(){
        System.out.println("-----------------------------------------------------------------------------");
        System.out.println("                               MENU DE AYUDA");
        System.out.println("-----------------------------------------------------------------------------");
        System.out.println("-ayuda:Muestra los comandos disponibles para ayudar al jugador");
        System.out.println("-mirar:Indica en que habitacion estas y si hay objetos en la sala");
        System.out.println("-ir:Permite moverte entre salas/habitaciones (puedes IZQUIERDA y DERECHA)");
        System.out.println("-coger:Permite coger objetos que hayan en las habitaciones)");
        System.out.println("-inventario:Permite comprobar tu inventario actual)");
        System.out.println("-salir:Comando para acabar el juego con ciertos requisitos)");
        System.out.println("-----------------------------------------------------------------------------");

    }

    private static void funcionMirar(){
        System.out.println(habitaciones[habitacionActual]);
        System.out.print("Objetos en la sala: ");
        MiEntradaSalida.imprimirNoNulos( objetosMapa[habitacionActual]);
        System.out.println();
    }

    private static void funcionInventario(){
        System.out.print("Inventario: ");
        MiEntradaSalida.imprimirNoNulos(inventario);
        System.out.println();
    }

    /*
    (Opcional - Buenas Prácticas)
    Si el 'switch' se vuelve muy grande, podéis crear métodos privados
    para organizar el código, por ejemplo:
    private static void procesarComandoCoger(String comando) { ... }
    private static void mostrarInfoHabitacion() { ... }
    */

    }

