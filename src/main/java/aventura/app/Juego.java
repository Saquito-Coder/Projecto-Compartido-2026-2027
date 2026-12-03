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
                case "ir": {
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
                    break;
                }

                case "coger": {
                    boolean hayObjeto = false;

                    //Compruebo si hay objetos en la sala actual
                    for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
                        if (objetosMapa[habitacionActual][i] != null){
                            hayObjeto = true;
                            break;

                        }
                    }
                    //En caso de que si hay pregunto q objeto quiere coger
                    if (hayObjeto){
                        System.out.print("¿Qué objeto quieres coger?\n -");
                        MiEntradaSalida.imprimirNoNulos(objetosMapa[habitacionActual]);
                        System.out.print("\n> ");
                        String objetoPedido = scanner.nextLine().toLowerCase(Locale.ROOT).trim();

                        int indiceObjeto = -1;
                        //Recorro los objetos de habitacion y si encuentro el objeto q busco se lo digo a la variable auxiliar
                        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
                            if (objetosMapa[habitacionActual][i] != null && objetosMapa[habitacionActual][i].equals(objetoPedido)) {
                                indiceObjeto = i;
                                break;
                            }
                        }

                        if (indiceObjeto != -1) {
                            boolean objetoGuardado = false;
                            //Si el inventario esta vacio paso el objeto a mi inventario y el objeto lo pongo a null
                            //para q desaparezca del mapa y se lo muestro al jugador
                            for (int j = 0; j < inventario.length; j++) {
                                if (inventario[j] == null) {
                                    inventario[j] = objetoPedido;
                                    objetosMapa[habitacionActual][indiceObjeto] = null;
                                    objetoGuardado = true;
                                    System.out.println("Has cogido: " + objetoPedido);
                                    System.out.print("Inventario:");
                                    MiEntradaSalida.imprimirNoNulos(inventario);
                                    System.out.println(" ");
                                    break;
                                }
                            }

                            if (!objetoGuardado) {
                                System.out.println("No tienes espacio en el inventario."); //Si no se ha llegado a cambiar objetoGuardado a true es porque el objeto no existia/mal introducido o el inventario esta lleno
                            }
                        } else {
                            System.out.println("Ese objeto no está aquí.");
                        }
                        break;
                    }
                    System.out.println("En esta sala no hay objetos");
                }

                case "salir":{
                    if (habitacionActual == 2){
                    boolean tieneLlave = false;
                        for (String s : inventario) {
                            if (s.equals("codigo")) {
                                tieneLlave = true;
                                break;
                            }
                        }
                        if (tieneLlave){
                            System.out.println("Sacas el codigo de tu mochila y abres la puerta y huyes es una pequeña nave de rescate");
                            jugando = false;
                        }else System.out.println("Necesitas el codigo de 4 numeros para abir la puerta");

                    }else System.out.println("Para salir tienes que estar en la sala de escape (ULTIMA SALA) y tener el codigo para abrir la puerta");
                    break;
                }
            }

        }
        scanner.close();
    }


    /*
    (Opcional - Buenas Prácticas)
    Si el 'switch' se vuelve muy grande, podéis crear métodos privados
    para organizar el código, por ejemplo:
    private static void procesarComandoCoger(String comando) { ... }
    private static void mostrarInfoHabitacion() { ... }
    */

    }

