package world;

import entities.Player;
import game.Utils;

public class EventFactory {
    public static void generarEventoAleatorio(Player jugador, int piso) {
        int evento = Utils.generarNumero(1, 100);
        
        if (evento <= 25) {
            
            eventoPositivo(jugador);
        } else if (evento <= 40) {
            
            eventoNegativo(jugador);
        } else if (evento <= 60) {
           
            revelacionHistoria(piso);
        }
        
    }

    private static void eventoPositivo(Player jugador) {
        String[] eventos = {
            "Encuentras un manantial curativo. Recuperas 20 HP.",
            "Hallas provisiones abandonadas. Obtienes una poción.",
            "Una brisa reconfortante te envuelve. Te sientes renovado.",
            "Descansas en un lugar seguro. Recuperas energía."
        };
        
        String evento = eventos[Utils.generarNumero(0, eventos.length - 1)];
        System.out.println("\n*** EVENTO: " + evento + " ***");
        
        if (evento.contains("HP")) {
            jugador.curar(20);
        } else if (evento.contains("poción")) {
            jugador.agregarItem(new items.Consumable("Poción de Vida", "Restaura 30 HP", 30, 1));
        }
    }

    private static void eventoNegativo(Player jugador) {
        String[] eventos = {
            "Una trampa antigua se activa. Pierdes 15 HP.",
            "Visiones aterradoras te atormentan. Pierdes concentración.",
            "El ambiente te debilita. Te sientes más vulnerable.",
            "Recuerdos dolorosos resurgen. Pierdes algo de salud."
        };
        
        String evento = eventos[Utils.generarNumero(0, eventos.length - 1)];
        System.out.println("\n*** EVENTO: " + evento + " ***");
        
        if (evento.contains("HP")) {
            jugador.recibirDano(15);
        }
    }

    private static void revelacionHistoria(int piso) {
        String[][] revelaciones = {
            {"Recuerdas fragmentos de un juramento... 'Protegeré la orden'", 
             "Una voz familiar: 'Kael, ¿por qué lo hiciste?'"},
            {"Ves fantasmas de tus hermanos... te señalan acusadoramente",
             "Recuerdas su entrenamiento... eran como una familia"},
            {"El rostro de tu aprendiz aparece... lleno de decepción",
             "'Me enseñaste todo... y luego me abandonaste'"},
            {"Ilusiones muestran versiones alternativas de tus decisiones",
             "¿Y si hubieras elegido diferente?"},
            {"Tomas prohibidas... conocimiento que no debiste buscar",
             "Los secretos que descubriste condenaron a la orden"},
            {"Cada pecado toma forma... orgullo, envidia, ira",
             "Tus errores se materializan para enfrentarte"},
            {"Tu reflejo habla: 'Soy lo que pudiste ser'",
             "La sombra susurra verdades que no quieres oír"},
            {"Ves al Maestro en su trono... sonriendo siniestramente",
             "La verdad final se acerca... prepárate"}
        };

        if (piso >= 1 && piso <= 8) {
            String revelacion = revelaciones[piso-1][Utils.generarNumero(0, 1)];
            System.out.println("\n*** RECUERDO: " + revelacion + " ***");
        }
    }
}