package system;

import entities.Player;
import entities.Enemy;
import game.Utils;
import java.util.Scanner;

public class Combat {
    private static Scanner scanner = new Scanner(System.in);

    public static void combate(Player jugador, Enemy enemigo) {
        System.out.println("\n════════════════════════════════════════");
        System.out.println("               COMBATE                  ");
        System.out.println("════════════════════════════════════════");
        
        
        if (enemigo.esJefe()) {
            mostrarDialogoJefe(enemigo, jugador.getNombre());
            Utils.pausa(2000);
        }
        
        
        if (enemigo.getNombre().equals("Mr. Sombra") || enemigo.getNombre().equals("Estafador")) {
            encontrarVendedor(jugador, enemigo);
            return;
        }
        
        int turno = 0;
        boolean jugadorPrimero = jugador.getVelocidad() >= enemigo.getVelocidad();
        
        while (jugador.estaVivo() && enemigo.estaVivo()) {
            turno++;
            mostrarEstadoCombate(jugador, enemigo);
            
           
            if (enemigo.esJefe() && turno % 3 == 0) {
                mostrarDialogoCombate(enemigo);
                Utils.pausa(1000);
            }
            
           
            if (jugadorPrimero || turno % 2 == 1) {
                turnoJugador(jugador, enemigo);
                if (!enemigo.estaVivo()) break;
                turnoEnemigo(jugador, enemigo);
            } else {
                turnoEnemigo(jugador, enemigo);
                if (!jugador.estaVivo()) break;
                turnoJugador(jugador, enemigo);
            }
            
            Utils.pausa(1000);
        }
        
        if (!enemigo.estaVivo()) {
           
            if (enemigo.esJefe()) {
                mostrarDialogoDerrota(enemigo);
                Utils.pausa(1500);
            }
            
            System.out.println("\n¡Has derrotado a " + enemigo.getNombre() + "!");
            jugador.ganarExperiencia(enemigo.getExperienciaOtorgada());
            jugador.ganarDinero(enemigo.getDineroOtorgado());
            
            
            if (!enemigo.getNombre().equals("Mr. Sombra") && !enemigo.getNombre().equals("Estafador")) {
                items.Item botin = enemigo.soltarBotin();
                if (botin != null) {
                    System.out.println("¡Has obtenido: " + botin.getNombre() + "!");
                    jugador.agregarItem(botin);
                }
            }
        }
    }

    private static void encontrarVendedor(Player jugador, Enemy vendedor) {
        System.out.println("\n*** ENCUENTRO ESPECIAL ***");
        
        if (vendedor.getNombre().equals("Mr. Sombra")) {
            System.out.println("Mr. Sombra: '¡Bienvenido, viajero! Tengo objetos especiales para ti...'");
            System.out.println("'Por una modesta suma, puedo ofrecerte ayuda en tu viaje.'");
            
            
            ofrecerTienda(jugador);
            
        } else { 
            int dineroRobado = Math.abs(vendedor.getDineroOtorgado());
            System.out.println("Errante: '¡Oye, amigo! Tengo una oferta increíble para ti...'");
            System.out.println("'Solo " + dineroRobado + " monedas por esta 'poción milagrosa'...'");
            
            System.out.println("\n1. Comprar la poción (" + dineroRobado + " monedas)");
            System.out.println("2. Rechazar la oferta");
            System.out.print("Elige: ");
            
            String opcion = scanner.nextLine();
            if (opcion.equals("1")) {
                if (jugador.gastarDinero(dineroRobado)) {
                    System.out.println("¡Has sido estafado! La poción era agua común.");
                    System.out.println("El estafador huye riendo con tu dinero.");
                } else {
                    System.out.println("No tienes suficiente dinero. El estafador se aleja decepcionado.");
                }
            } else {
                System.out.println("Rechazas la oferta sospechosa. El estafador se aleja murmurando.");
            }
        }
    }

    private static void ofrecerTienda(Player jugador) {
        boolean enTienda = true;
        
        while (enTienda) {
            System.out.println("\n--- TIENDA DE MR. SOMBRA ---");
            System.out.println("Tus monedas: " + jugador.getDinero());
            System.out.println("1. Poción de Vida - 15 monedas");
            System.out.println("2. Poción Mayor - 30 monedas");
            System.out.println("3. Espada Mejorada - 50 monedas");
            System.out.println("4. Armadura Reforzada - 40 monedas");
            System.out.println("5. Salir de la tienda");
            System.out.print("Elige: ");
            
            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1":
                    if (jugador.gastarDinero(15)) {
                        jugador.agregarItem(new items.Consumable("Poción de Vida", "Restaura 30 HP", 30, 1));
                        System.out.println("¡Compra exitosa! Obtienes una Poción de Vida.");
                    } else {
                        System.out.println("No tienes suficiente dinero.");
                    }
                    break;
                case "2":
                    if (jugador.gastarDinero(30)) {
                        jugador.agregarItem(new items.Consumable("Poción Mayor", "Restaura 50 HP", 50, 1));
                        System.out.println("¡Compra exitosa! Obtienes una Poción Mayor.");
                    } else {
                        System.out.println("No tienes suficiente dinero.");
                    }
                    break;
                case "3":
                    if (jugador.gastarDinero(50)) {
                        jugador.agregarItem(new items.Weapon("Espada Mejorada", "Espada de calidad", 10, 2));
                        System.out.println("¡Compra exitosa! Obtienes una Espada Mejorada.");
                    } else {
                        System.out.println("No tienes suficiente dinero.");
                    }
                    break;
                case "4":
                    if (jugador.gastarDinero(40)) {
                        jugador.agregarItem(new items.Armor("Armadura Reforzada", "Armadura resistente", 8));
                        System.out.println("¡Compra exitosa! Obtienes una Armadura Reforzada.");
                    } else {
                        System.out.println("No tienes suficiente dinero.");
                    }
                    break;
                case "5":
                    System.out.println("Mr. Sombra: '¡Vuelve pronto, viajero!'");
                    enTienda = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
            
            if (enTienda) {
                System.out.println("\n¿Deseas comprar algo más? (s/n)");
                String continuar = scanner.nextLine();
                if (!continuar.equalsIgnoreCase("s")) {
                    System.out.println("Mr. Sombra: '¡Vuelve pronto, viajero!'");
                    enTienda = false;
                }
            }
        }
    }

    private static void mostrarDialogoJefe(Enemy jefe, String nombreJugador) {
        String dialogo = "";
        
        switch (jefe.getNombre()) {
            case "Aprendiz Corrompido":
                dialogo = "\"¿Por qué, " + nombreJugador + "? ¿Por qué me abandonaste?\n" +
                         "El Maestro me mostró la verdad... ¡tú eres el traidor!\"";
                break;
            case "Tu Sombra":
                dialogo = "\"Soy todo lo que pudiste ser, " + nombreJugador + ".\n" +
                         "Cada elección cobarde, cada oportunidad perdida...\n" +
                         "¡Hoy enfrentarás tu propia mediocridad!\"";
                break;
            case "Maestro de la Orden":
                dialogo = "\"Al fin te tengo frente a mí, " + nombreJugador + ".\n" +
                         "Creciste creyendo en mentiras, luchando por una causa corrupta.\n" +
                         "Pero hoy... ¡conocerás la verdad!\"";
                break;
            default:
                if (jefe.getNombre().contains("Guardián")) {
                    dialogo = "\"No pasarás, " + nombreJugador + ". Esta torre será tu tumba.\"";
                } else {
                    dialogo = "\"Prepárate para enfrentar tu destino, " + nombreJugador + "!\"";
                }
        }
        
        System.out.println("\n*** " + jefe.getNombre() + " ***");
        System.out.println(dialogo);
    }

    private static void mostrarDialogoCombate(Enemy jefe) {
        String[] dialogos = {
            "\"¡Tu técnica es débil!\"",
            "\"¿Así luchaban en la orden?\"", 
            "\"¡No puedes ganar!\"",
            "\"Veo el miedo en tus ojos.\"",
            "\"¡Eres un fracaso!\"",
            "\"La orden estaba podrida desde el inicio.\"",
            "\"Tus hermanos murieron por tu culpa!\"",
            "\"¿Recuerdas sus rostros? ¡Sus últimas miradas!\""
        };
        
        String dialogo = dialogos[(int)(Math.random() * dialogos.length)];
        System.out.println("\n" + jefe.getNombre() + ": " + dialogo);
    }

    private static void mostrarDialogoDerrota(Enemy jefe) {
        String dialogo = "";
        
        switch (jefe.getNombre()) {
            case "Aprendiz Corrompido":
                dialogo = "\"Perdóname, maestro... ahora veo... fue él...\"";
                break;
            case "Tu Sombra":
                dialogo = "\"Tal vez... aún hay esperanza para ti...\"";
                break;
            case "Maestro de la Orden":
                dialogo = "\"No... no puede ser... la profecía... era cierta...\"";
                break;
            default:
                dialogo = "\"Imposible... has... mejorado...\"";
        }
        
        System.out.println("\n*** " + jefe.getNombre() + " ***");
        System.out.println(dialogo);
    }

    private static void mostrarEstadoCombate(Player jugador, Enemy enemigo) {
        System.out.println("\n----------------------------------------");
        System.out.println(jugador.getNombre() + ": " + jugador.getVida() + "/" + jugador.getVidaMaxima() + " HP");
        System.out.println(enemigo.getNombre() + ": " + enemigo.getVida() + "/" + enemigo.getVidaMaxima() + " HP");
        System.out.println("----------------------------------------");
    }

    private static void turnoJugador(Player jugador, Enemy enemigo) {
        System.out.println("\nTu turno:");
        System.out.println("1. Atacar");
        System.out.println("2. Usar objeto");
        System.out.println("3. Intentar huir");
        
        System.out.print("Elige una acción: ");
        String accion = scanner.nextLine();
        
        switch (accion) {
            case "1":
                int danoJugador = jugador.calcularDano(enemigo);
                enemigo.recibirDano(danoJugador);
                System.out.println("Atacas a " + enemigo.getNombre() + " por " + danoJugador + " de daño!");
                break;
            case "2":
                jugador.usarObjeto();
                break;
            case "3":
                if (Utils.probabilidad(40)) {
                    System.out.println("Logras huir del combate!");
                    return;
                } else {
                    System.out.println("No puedes huir!");
                }
                break;
            default:
                System.out.println("Acción no válida. Pierdes tu turno.");
        }
    }

    private static void turnoEnemigo(Player jugador, Enemy enemigo) {
        System.out.println("\nTurno de " + enemigo.getNombre() + ":");
        int danoEnemigo = enemigo.calcularDano(jugador);
        jugador.recibirDano(danoEnemigo);
        System.out.println(enemigo.getNombre() + " te ataca por " + danoEnemigo + " de daño!");
    }
}