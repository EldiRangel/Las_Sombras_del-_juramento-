package world;

import entities.Enemy;
import items.Item;

public class Room {
    private String nombre;
    private Enemy enemigo;
    private boolean explorada;
    private boolean tieneCofre;
    private boolean cofreAbierto;

    public Room(String nombre, Enemy enemigo) {
        this.nombre = nombre;
        this.enemigo = enemigo;
        this.explorada = false;
        this.tieneCofre = (Math.random() < 0.3); 
        this.cofreAbierto = false;
    }

    public void explorar() {
        this.explorada = true;
    }
    
    public Item abrirCofre() {
        if (tieneCofre && !cofreAbierto) {
            cofreAbierto = true;
            return items.LootTable.generarBotinCofre();
        }
        return null;
    }

    
    public String getNombre() { return nombre; }
    public Enemy getEnemigo() { return enemigo; }
    public boolean isExplorada() { return explorada; }
    public boolean tieneEnemigo() { return enemigo != null && enemigo.estaVivo(); }
    public boolean tieneCofre() { return tieneCofre && !cofreAbierto; }
    public boolean isCofreAbierto() { return cofreAbierto; }
}