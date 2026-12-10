package aventura.app;

import aventura.utils.MiEntradaSalida;

import java.util.Locale;
import java.util.Scanner;


public class Juego {

    private static String descripcionJuego = "La nave perdio la conexion con LA TIERRA, los motores estaban fallando y el oxigeno se estaba agotando. " +
            "Pero algo pasó , cuando estabas viajando con tu equipo explorando una galaxia desconocida ,se escucho una fuerte explosion y todo se volvio negro , cuando abriste los ojos y tu equipo habia desaparecido , las alarmas sonaron avisando de los problemas que habia en la nave ." +
            "Resuelve acertijos , agarra objetos clave y resuelve acertijos . ¿Conseguiras escapar sano y salvo?";

    // El mapa de habitaciones.
    private static String[] habitaciones = {
            "Estás en la sala de control de la nave. Hay una puerta a la DERECHA.",  // Posición 0
            "Estás en el pasillo principal de la nave. Hay puertas a la DERECHA y a la IZQUIERDA.", // Posición 1
            "Estás en la sala de escape. La puerta de emergencia está bloqueada y necesitas encontrar el código para abrirla.", // Posición 2
    };

    // Los objetos que hay en cada habitación.
    private static String[][] objetosMapa = {
            {"bombona de oxigeno","linterna" },           // Objetos en Habitación 0
            {"llave inglesa" , null},           // Objetos en Habitación 1
            {"botiquin", "codigo de seguridad"},      // Objetos en Habitación 2
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];

    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean jugando = true;

        System.out.println("¡Bienvenido a 'TU PROPIA AVENTURA'!");
        System.out.println("------------------------------------------------------------------------------------");
        System.out.println(descripcionJuego);
        System.out.println("------------------------------------------------------------------------------------");
        System.out.println(habitaciones[habitacionActual]);

        while (jugando) {
            System.out.print("Introduce un comando");
            System.out.print("\n> ");

            String comandoIntroducido = scanner.nextLine().toLowerCase(Locale.ROOT).trim();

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

    /**
     * Metodo que pregunta a donde quieres moverte y tu eligues la dirrecion comprobando los limites segun
     * habitaciones[habitacionActual]
     * @param scanner El que va a leer la direecion a la que vas
     */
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

    /**
     * Metodo que comprueba si hay objetos en tu habitacionActual si los hay entra y pregunta que objeto coger y si existe
     * ese objeto a coger y tienes espacio en el inventario lo guarda y lo borra en el mapa si no nada
     * @param scanner El que va a leer el objeto que vas a querer coger
     */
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

    /**
     *Metodo que permite acabar el juego si cumples con un objeto en tu inventario y estas en un lugar especifico
     * el metodo comprueba si estas en la sala de escape si estas continua y comprueba si tienes el objeto para salir
     * si lo tienes tambien devuelve falso que hace q el juego acabe y finalice el programa
     * @return True si se cumple los requisitos para salir False si no cumples algunos de los 2 requisitos
     */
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

    /**
     * Metodoo que muestra un menu apra ayudar al jugador
     */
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

    /**
     * Metodo que indica la habitacionActual y los objetos en objetosMapa[habitacionActual]
     */
    private static void funcionMirar(){
        System.out.println(habitaciones[habitacionActual]);
        System.out.print("Objetos en la sala: ");
        MiEntradaSalida.imprimirNoNulos( objetosMapa[habitacionActual]);
        System.out.println();
    }

    /**
     * Metodo que indica que tienes en tu inventario
     */
    private static void funcionInventario(){
        System.out.print("Inventario: ");
        MiEntradaSalida.imprimirNoNulos(inventario);
        System.out.println();
    }

    }

