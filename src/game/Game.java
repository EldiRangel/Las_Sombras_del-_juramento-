package game;

import entities.Player;
import world.Dungeon;
import system.Combat;
import java.util.Scanner;

public class Game {
    private Player jugador;
    private Dungeon mazmorra;
    private Scanner scanner;
    private boolean juegoActivo;

    public Game() {
        scanner = new Scanner(System.in);
        juegoActivo = true;
    }

    public void iniciar() {
        mostrarIntroduccionCompleta();
        inicializarJugador();
        comenzarAventura();
    }

    private void mostrarIntroduccionCompleta() {
        Utils.limpiarPantalla();
        System.out.println("================================================");
        System.out.println("           LAS SOMBRAS DEL JURAMENTO           ");
        System.out.println("               Por Eldi y Luis               ");
        System.out.println("================================================");
        
        Utils.pausa(2000);
        
        System.out.println("\n 1990 en algun lugar del infierno terrenal...");
        System.out.println("Despiertas en la mas absoluta oscuridad...");
        Utils.pausa(1500);
        System.out.println("Tu cabeza late con dolor, tus recuerdos son fragmentos dispersos...");
        Utils.pausa(1500);
        System.out.println("Una voz susurra en tu mente: 'Despierta... traicionero...'");
        Utils.pausa(1500);
        System.out.println("A tu alrededor, solo piedras frias y cadenas oxidadas...");
        Utils.pausa(1500);
        System.out.println("Estas en la Prision del Juramento, el nivel mas bajo de la Torre del Olvido.");
        Utils.pausa(1500);
        System.out.println("Debes ascender por los 8 pisos para descubrir la verdad...");
        Utils.pausa(1500);
        System.out.println("Quien eres? Por que te llaman traidor?");
        Utils.pausa(1500);
        
        System.out.println("\nPresiona ENTER para continuar...");
        scanner.nextLine();
    }

    private void inicializarJugador() {
        Utils.limpiarPantalla();
        System.out.println("================================================");
        System.out.println("           CREACION DE PERSONAJE               ");
        System.out.println("================================================");
        
        System.out.println("\nMiras tus manos, tratando de recordar...");
        System.out.println("Un nombre viene a tu mente...");
        System.out.print("\nCual es tu nombre? ");
        
        String nombre = scanner.nextLine().trim();
        
        if (nombre.isEmpty()) {
            nombre = "Kael";
            System.out.println("El nombre 'Kael' resuena en tu memoria...");
        }
        
        jugador = new Player(nombre, 100, 15, 10, 12);
        
        System.out.println("\nTe llamas " + nombre + "...");
        Utils.pausa(1000);
        System.out.println("Sientes una fuerza interior que despierta...");
        Utils.pausa(1000);
        System.out.println("Memorias de combate regresan a ti...");
        Utils.pausa(1000);
        
        System.out.println("\nPresiona ENTER para aceptar tu destino...");
        scanner.nextLine();
    }

    private void comenzarAventura() {
        Utils.limpiarPantalla();
        System.out.println("================================================");
        System.out.println("         PREPARATE PARA LA AVENTURA             ");
        System.out.println("================================================");
        
        System.out.println("\nTe levantas lentamente...");
        Utils.pausa(1500);
        System.out.println("Las cadenas se rompen con facilidad, como si esperaran tu despertar.");
        Utils.pausa(1500);
        System.out.println("Una puerta pesada se abre frente a ti...");
        Utils.pausa(1500);
        System.out.println("La voz susurra nuevamente: 'Asciende... enfrenta tu pasado...'");
        Utils.pausa(1500);
        System.out.println("\n" + jugador.getNombre() + ", la Torre del Olvido te espera...");
        
        System.out.println("\nPresiona ENTER para entrar en la torre...");
        scanner.nextLine();
        
        mazmorra = new Dungeon();
        juegoPrincipal();
    }

    private void juegoPrincipal() {
        while (juegoActivo && jugador.estaVivo() && !mazmorra.juegoCompletado()) {
            cicloPrincipal();
        }
        finalizarJuego();
    }

    private void cicloPrincipal() {
        mostrarEstado();
        mostrarMenu();
        procesarComando();
    }

    private void mostrarEstado() {
        System.out.println("\n================================================");
        System.out.println("Piso: " + mazmorra.getPisoActual().getNombre());
        System.out.println("Sala: " + (mazmorra.getSalaActual() + 1) + "/5");
        System.out.println("HP: " + jugador.getVida() + "/" + jugador.getVidaMaxima());
        System.out.println("Ataque: " + jugador.getAtaque());
        System.out.println("Defensa: " + jugador.getDefensa());
        System.out.println("Velocidad: " + jugador.getVelocidad());
        System.out.println("================================================");
    }

    private void mostrarMenu() {
        System.out.println("\nQue deseas hacer?");
        System.out.println("1. Explorar sala actual");
        System.out.println("2. Avanzar a siguiente sala");
        System.out.println("3. Usar objeto");
        System.out.println("4. Descansar (recuperar vida)");
        System.out.println("5. Ver inventario");
        System.out.println("6. Escuchar la voz interna");
        System.out.println("7. Guardar partida");
        System.out.println("8. Salir del juego");
    }

    private void procesarComando() {
        System.out.print("\nElige una opcion: ");
        String comando = scanner.nextLine();
        
        switch (comando) {
            case "1":
                mazmorra.explorarSalaActual(jugador);
                break;
            case "2":
                mazmorra.avanzarSala(jugador);
                break;
            case "3":
                jugador.usarObjeto();
                break;
            case "4":
                jugador.descansar();
                break;
            case "5":
                jugador.mostrarInventario();
                break;
            case "6":
                Story.escucharVozInterna(mazmorra.getPisoActualNumero());
                break;
            case "7":
                system.SaveManager.guardarPartida(jugador, mazmorra);
                break;
            case "8":
                System.out.println("Estas seguro de que quieres salir? (s/n)");
                String respuesta = scanner.nextLine();
                if (respuesta.equalsIgnoreCase("s")) {
                    juegoActivo = false;
                }
                break;
            default:
                System.out.println("Comando no valido.");
        }
    }

    private void finalizarJuego() {
        Utils.limpiarPantalla();
        
        if (mazmorra.juegoCompletado()) {
            Story.mostrarFinal(jugador.getNombre());
        } else if (!jugador.estaVivo()) {
            System.out.println("================================================");
            System.out.println("             HAS CAIDO...                      ");
            System.out.println("================================================");
            System.out.println("\nLa oscuridad te consume, " + jugador.getNombre() + "...");
            System.out.println("La Torre del Olvido reclama otra alma perdida.");
            System.out.println("Tal vez en otro ciclo, la verdad sea revelada...");
        } else {
            System.out.println("Hasta la proxima, " + jugador.getNombre() + "...");
        }
        
        System.out.println("\nGracias por jugar Las Sombras del Juramento!");
        scanner.close();
    }
}