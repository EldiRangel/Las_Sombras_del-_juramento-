package game;

public class Story {

    public static void escucharVozInterna(int piso) {
        String[] voces = {
            "Piso 1: '¿Por que nos traicionaste? Eramos hermanos...'",
            "Piso 2: 'Tus hermanos caídos te observan... sus almas claman justicia'", 
            "Piso 3: 'El aprendiz que abandonaste te espera... le fallaste'",
            "Piso 4: 'Nada es lo que parece, traidor... ¿quien eres realmente?'",
            "Piso 5: 'El conocimiento que buscaste te condeno... la curiosidad tiene precio'",
            "Piso 6: 'Tus pecados te persiguen... cada error tiene consecuencias'",
            "Piso 7: 'Enfrenta tu propia sombra... lo que pudiste ser te juzga'",
            "Piso 8: 'El Maestro te espera en el trono... la verdad duele más que la mentira'"
        };
        
        System.out.println("\n*** Cierras los ojos y escuchas... ***");
        Utils.pausa(1000);
        
        if (piso >= 1 && piso <= 8) {
            System.out.println("« " + voces[piso-1] + " »");
        } else {
            System.out.println("« Silencio... por ahora. Pero la verdad se acerca »");
        }
        Utils.pausa(2000);
    }

    public static void mostrarRecuerdoPiso(int piso) {
        String[] recuerdos = {
            
            "\nRECUERDO \n" +
            "Despiertas en cadenas... la Prisión del Juramento.\n" +
            "Fragmentos de un juramento roto resuenan en tu mente:\n" +
            "'Protegeré la Orden del Alba con mi vida...'\n" +
            "¿Qué pasó? ¿Por qué te llaman traidor?",
            
            
            "\n*RECUERDO \n" +
            "Las tumbas de tus hermanos... cada nombre te resulta familiar.\n" +
            "Eran tu familia, los que juraste proteger.\n" +
            "Sus espíritus te observan, no con odio, sino con tristeza.\n" +
            "Algo terrible sucedió aquí...",
            
            
            "\n RECUERDO \n" +
            "El rostro de tu aprendiz aparece claramente.\n" +
            "Le enseñaste todo lo que sabías... confiaba en ti.\n" +
            "¿Por qué está corrompido? ¿Qué le hicieron?\n" +
            "Alguien manipuló su mente contra ti.",
            
            
            "\nRECUERDO \n" +
            "Recuerdas el Puente del Engaño... aquí encontraste\n" +
            "documentos que no cuadraban. Evidencia manipulada.\n" +
            "Alguien fabricó tu traición. Estás siendo culpado\n" +
            "por crímenes que no cometiste.",
            
            
            "\n*** RECUERDO ***\n" +
            "Los archivos prohibidos revelan la verdad:\n" +
            "El Maestro tenía un pacto con las Sombras Antiguas.\n" +
            "Descubriste su traición y él te tendió una trampa.\n" +
            "Tu 'traición' era en realidad lealtad.",
            
            
            "\n*** RECUERDO ***\n" +
            "Tus 'pecados' toman nuevo significado:\n" +
            "Cada elección difícil, cada sacrificio...\n" +
            "eran intentos de salvar a la orden de la corrupción.\n" +
            "El Maestro distorsionó tu heroísmo en villanía.",
            
           
            "\n RECUERDO \n" +
            "Tu sombra refleja al guerrero que pudiste ser.\n" +
            "El hombre en que te convertiste por las mentiras.\n" +
            "El Maestro no solo te traicionó... destruyó tu potencial.\n" +
            "Tu verdadero yo lucha por emerger.",
            
            
            "\nRECUERDO \n" +
            "Todo encaja ahora. La verdad completa:\n" +
            "El Maestro pactó con la oscuridad y te culpó a ti.\n" +
            "Tus hermanos murieron creyendo sus mentiras.\n" +
            "Tu aprendiz fue corrompido para silenciarte.\n" +
            "Es hora de enfrentar al verdadero traidor."
        };
        
        if (piso >= 1 && piso <= 8) {
            System.out.println(recuerdos[piso - 1]);
            Utils.pausa(4000);
        }
    }

    public static void mostrarFinal(String nombreJugador) {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                      VERDAD COMPLETA                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        
        System.out.println("\n" + nombreJugador + ", nunca fuiste el traidor.");
        Utils.pausa(1500);
        System.out.println("El Maestro de la Orden pactó con las Sombras antiguas.");
        Utils.pausa(1500);
        System.out.println("Descubriste su traición y él te tendió una trampa.");
        Utils.pausa(1500);
        System.out.println("Tus hermanos murieron creyendo en la mentira que él creó.");
        Utils.pausa(1500);
        System.out.println("Tu aprendiz fue corrompido para asegurar tu silencio.");
        Utils.pausa(1500);
        
        System.out.println("\nPero ahora...");
        Utils.pausa(1000);
        System.out.println("La verdad ha sido revelada.");
        Utils.pausa(1000);
        System.out.println("Los espíritus de tus hermanos pueden descansar en paz.");
        Utils.pausa(1000);
        System.out.println("Y tu nombre ha sido limpiado.");
        Utils.pausa(2000);
        
        System.out.println("\n¿Es este el final de tu viaje...");
        Utils.pausa(1000);
        System.out.println("o el comienzo de una nueva leyenda?");
        Utils.pausa(2000);
    }

    public static String getNombrePiso(int numeroPiso) {
        String[] pisos = {
            "Prisión del Juramento", "Cripta de los Jurados", "Sala del Recuerdo",
            "Puente del Engaño", "Biblioteca Silenciada", "Torre de los Pecados", 
            "Cámara del Eco", "Trono del Traidor"
        };
        return (numeroPiso >= 1 && numeroPiso <= 8) ? pisos[numeroPiso - 1] : "Desconocido";
    }

    public static String getDescripcionPiso(int numeroPiso) {
        String[] descripciones = {
            "Donde los juramentos se rompen y los recuerdos comienzan a regresar",
            "Los espíritus de tus hermanos guardan fragmentos de la verdad",
            "Los rostros del pasado confrontan las mentiras del presente", 
            "La realidad se distorsiona, revelando las falsedades",
            "El conocimiento prohibido contiene las pruebas de la traicion",
            "Los sacrificios pasados toman significado en la luz de la verdad",
            "Tu esencia confronta la persona en que te convirtieron",
            "El enfrentamiento final con el arquitecto de todas las mentiras"
        };
        return (numeroPiso >= 1 && numeroPiso <= 8) ? descripciones[numeroPiso - 1] : "Lugar misterioso";
    }
}