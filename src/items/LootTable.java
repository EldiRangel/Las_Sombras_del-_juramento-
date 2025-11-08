package items;

import game.Utils;

public class LootTable {
    
    public static Item generarBotin(boolean esJefe) {
        if (esJefe) {
            return generarBotinJefe();
        } else {
            return generarBotinNormal();
        }
    }
    
    public static Item generarBotinCofre() {
        int probabilidad = Utils.generarNumero(1, 100);
        
        if (probabilidad <= 30) {
            
            int cantidadDinero = Utils.generarNumero(20, 50);
            return new Consumable("Bolsa de Monedas", "Contiene " + cantidadDinero + " monedas", cantidadDinero, 1);
        } else if (probabilidad <= 60) {
            
            return new Weapon(generarNombreArma(), "Arma encontrada en cofre", 
                Utils.generarNumero(8, 20), Utils.generarNumero(1, 5));
        } else if (probabilidad <= 90) {
            
            String[] pociones = {"Poción de Vida", "Poción Mayor", "Poción Épica"};
            int[] efectos = {30, 50, 80};
            int index = Utils.generarNumero(0, 2);
            return new Consumable(pociones[index], "Restaura " + efectos[index] + " HP", efectos[index], 1);
        } else {
            
            return new Armor(generarNombreArmadura(), "Armadura especial de cofre", 
                Utils.generarNumero(5, 15));
        }
    }
    
    private static Item generarBotinNormal() {
        int probabilidad = Utils.generarNumero(1, 100);
        
        if (probabilidad <= 30) {
            return new Consumable("Poción de Vida", "Restaura 30 HP", 30, 1);
        } else if (probabilidad <= 50) {
            return new Weapon(generarNombreArma(), "Arma básica", 
                Utils.generarNumero(5, 12), Utils.generarNumero(0, 2));
        } else if (probabilidad <= 70) {
            return new Armor(generarNombreArmadura(), "Armadura ligera", 
                Utils.generarNumero(3, 8));
        } else {
            return null;
        }
    }
    
    private static Item generarBotinJefe() {
        int probabilidad = Utils.generarNumero(1, 100);
        
        if (probabilidad <= 40) {
            return generarArmaJefe();
        } else if (probabilidad <= 70) {
            return generarArmaduraJefe();
        } else if (probabilidad <= 90) {
            return new Consumable("Poción Épica", "Restaura 100 HP", 100, 1);
        } else {
            
            return generarItemLegendario();
        }
    }
    
    private static Item generarArmaJefe() {
        String[] armasJefe = {
            "Espada del Juicio Final", "Hacha de la Venganza", "Daga Traicionera",
            "Bastón de los Secretos", "Mazo del Castigo", "Arco de la Verdad"
        };
        
        String nombre = armasJefe[Utils.generarNumero(0, armasJefe.length - 1)];
        int ataque = Utils.generarNumero(20, 35);
        int velocidad = Utils.generarNumero(3, 8);
        
        return new Weapon(nombre, "Arma legendaria de un jefe", ataque, velocidad);
    }
    
    private static Item generarArmaduraJefe() {
        String[] armadurasJefe = {
            "Armadura del Guardián", "Cota de Mallas Élfica", "Túnica del Archimago",
            "Placas del Paladín", "Ropajes del Asesino", "Armadura de Escamas de Dragón"
        };
        
        String nombre = armadurasJefe[Utils.generarNumero(0, armadurasJefe.length - 1)];
        int defensa = Utils.generarNumero(12, 25);
        
        return new Armor(nombre, "Armadura legendaria de un jefe", defensa);
    }
    
    private static Item generarItemLegendario() {
        String[] itemsLegendarios = {
            "Amuleto de la Eternidad", "Anillo del Poder", "Capa de la Invisibilidad",
            "Guanteletes del Titán", "Yelmo del Sabio"
        };
        
        String nombre = itemsLegendarios[Utils.generarNumero(0, itemsLegendarios.length - 1)];
        
        
        return new Consumable(nombre, "Item legendario con poderes misteriosos", 200, 1);
    }
    
    
    private static String generarNombreArma() {
        String[] prefijos = {"Espada", "Hacha", "Daga", "Martillo", "Arco", "Lanza"};
        String[] sufijos = {"de Acero", "de Hierro", "del Dragón", "de la Muerte", "de la Luz", "del Viento"};
        return prefijos[Utils.generarNumero(0, prefijos.length - 1)] + " " + 
               sufijos[Utils.generarNumero(0, sufijos.length - 1)];
    }
    
    private static String generarNombreArmadura() {
        String[] tipos = {"Armadura", "Cota de Mallas", "Túnica", "Ropajes", "Placas", "Coraza"};
        String[] materiales = {"de Cuero", "de Hierro", "de Acero", "Élfica", "Encantada", "de Obsidiana"};
        return tipos[Utils.generarNumero(0, tipos.length - 1)] + " " + 
               materiales[Utils.generarNumero(0, materiales.length - 1)];
    }
}