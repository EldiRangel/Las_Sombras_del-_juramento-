package world;

import entities.Player;
import entities.Enemy;
import entities.EnemyFactory;
import system.Combat;
import game.Story;
import game.Utils;
import items.Item;
import java.util.Scanner;

public class Dungeon {
    private Floor[] pisos;
    private int pisoActual;
    private int salaActual;

    public Dungeon() {
        pisos = new Floor[8];
        for (int i = 0; i < 8; i++) {
            pisos[i] = new Floor(i + 1);
        }
        pisoActual = 1;
        salaActual = 0;
    }

    public void explorarSalaActual(Player jugador) {
        System.out.println("\nExploras la sala...");
        Utils.pausa(1000);
        
        Floor piso = pisos[pisoActual - 1];
        Room sala = piso.getSala(salaActual);
        
        if (!sala.isExplorada()) {
            sala.explorar();
            
            
            if (sala.tieneCofre()) {
                System.out.println("¡Encuentras un cofre misterioso!");
                System.out.println("1. Abrir cofre");
                System.out.println("2. Dejarlo");
                System.out.print("Elige: ");
                
                try {
                    Scanner scanner = new Scanner(System.in);
                    String opcion = scanner.nextLine();
                    if (opcion.equals("1")) {
                        Item botin = sala.abrirCofre();
                        if (botin != null) {
                            System.out.println("¡Has obtenido: " + botin.getNombre() + "!");
                            
                            
                            if (botin.getNombre().equals("Bolsa de Monedas")) {
                                int dineroCofre = ((items.Consumable) botin).getEfecto();
                                jugador.ganarDinero(dineroCofre);
                            } else {
                                jugador.agregarItem(botin);
                            }
                        }
                    } else {
                        System.out.println("Decides dejar el cofre...");
                    }
                } catch (Exception e) {
                    System.out.println("Decides no abrir el cofre...");
                }
            }
            
            
            if (sala.tieneEnemigo() && Utils.probabilidad(sala.tieneCofre() ? 50 : 70)) {
                System.out.println("¡Un enemigo te ataca!");
                Enemy enemigo = sala.getEnemigo();
                Combat.combate(jugador, enemigo);
                
                if (!enemigo.estaVivo()) {
                    Item botin = enemigo.soltarBotin();
                    if (botin != null) {
                        System.out.println("¡Has obtenido: " + botin.getNombre() + "!");
                        jugador.agregarItem(botin);
                    }
                }
            } else if (Utils.probabilidad(20)) {
                
                Item objeto = items.LootTable.generarBotin(false);
                if (objeto != null) {
                    System.out.println("Encuentras algo útil en el suelo...");
                    jugador.agregarItem(objeto);
                }
            } else if (!sala.tieneCofre()) {
                System.out.println("La sala está vacía... por ahora.");
            }
        } else {
            System.out.println("Ya has explorado esta sala completamente.");
            
            
            if (sala.tieneCofre()) {
                System.out.println("Hay un cofre sin abrir aquí.");
                System.out.println("1. Abrir cofre");
                System.out.println("2. Continuar");
                System.out.print("Elige: ");
                
                try {
                    Scanner scanner = new Scanner(System.in);
                    String opcion = scanner.nextLine();
                    if (opcion.equals("1")) {
                        Item botin = sala.abrirCofre();
                        if (botin != null) {
                            System.out.println("¡Has obtenido: " + botin.getNombre() + "!");
                            
                            
                            if (botin.getNombre().equals("Bolsa de Monedas")) {
                                int dineroCofre = ((items.Consumable) botin).getEfecto();
                                jugador.ganarDinero(dineroCofre);
                            } else {
                                jugador.agregarItem(botin);
                            }
                        }
                    }
                } catch (Exception e) {
                    
                }
            }
        }
    }

    public void avanzarSala(Player jugador) {
        if (salaActual < 4) {
            salaActual++;
            System.out.println("Avanzas a la siguiente sala...");
            System.out.println("Piso " + pisoActual + " - Sala " + (salaActual + 1));
        } else {
            
            System.out.println("\n════════════════════════════════════════");
            System.out.println("¡HAS LLEGADO A LA SALA FINAL DEL PISO!");
            System.out.println("════════════════════════════════════════");
            
            Enemy jefe = pisos[pisoActual - 1].getJefe();
            System.out.println("Te enfrentas a: " + jefe.getNombre());
            System.out.println(jefe.getDescripcion());
            
            Combat.combate(jugador, jefe);
            
            if (!jefe.estaVivo()) {
                System.out.println("¡Has derrotado al jefe del piso!");
                Item botin = jefe.soltarBotin();
                if (botin != null) {
                    System.out.println("¡El jefe soltó: " + botin.getNombre() + "!");
                    jugador.agregarItem(botin);
                }
                
                if (pisoActual < 8) {
                    subirPiso();
                } else {
                   
                    System.out.println("\n╔════════════════════════════════════════╗");
                    System.out.println("║          ¡HAS COMPLETADO EL JUEGO!     ║");
                    System.out.println("╚════════════════════════════════════════╝");
                    Story.mostrarFinal(jugador.getNombre());
                }
            }
        }
    }

    private void subirPiso() {
        pisoActual++;
        salaActual = 0;
        System.out.println("\n*** ASCIENDES AL PISO " + pisoActual + " ***");
        System.out.println(Story.getNombrePiso(pisoActual));
        System.out.println(Story.getDescripcionPiso(pisoActual));
        
        
        Story.mostrarRecuerdoPiso(pisoActual);
        Utils.pausa(2000);
    }

    public boolean juegoCompletado() {
        return pisoActual == 8 && salaActual == 4 && 
               !pisos[7].getSala(4).tieneEnemigo();
    }

   
    public Floor getPisoActual() { return pisos[pisoActual - 1]; }
    public int getPisoActualNumero() { return pisoActual; }
    public int getSalaActual() { return salaActual; }
}