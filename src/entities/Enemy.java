package entities;

import items.Item;
import items.LootTable;

public class Enemy {
    private String nombre;
    private int vida;
    private int vidaMaxima;
    private int ataque;
    private int defensa;
    private int velocidad;
    private String descripcion;
    private boolean esJefe;
    private int experienciaOtorgada;
    private int dineroOtorgado;

    public Enemy(String nombre, int vida, int ataque, int defensa, int velocidad, String descripcion, boolean esJefe, int experienciaOtorgada, int dineroOtorgado) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.velocidad = velocidad;
        this.descripcion = descripcion;
        this.esJefe = esJefe;
        this.experienciaOtorgada = experienciaOtorgada;
        this.dineroOtorgado = dineroOtorgado;
    }

    public int calcularDano(Player jugador) {
        int ataqueTotal = ataque;
        int defensaJugador = jugador.getDefensa();
        
        int danoBase = ataqueTotal - (defensaJugador / 3);
        danoBase = Math.max(danoBase, 1);
        
        double variacion = 0.85 + (Math.random() * 0.15);
        int danoVariado = (int)(danoBase * variacion);
        
        if (Math.random() < 0.0625) {
            System.out.println("¡GOLPE CRÍTICO ENEMIGO!");
            danoVariado *= 2;
        }
        
        return Math.max(danoVariado, 1);
    }

    public boolean esJefe() {
        return esJefe;
    }

    public int getExperienciaOtorgada() {
        return experienciaOtorgada;
    }

    public int getDineroOtorgado() {
        return dineroOtorgado;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void recibirDano(int dano) {
        vida -= dano;
        if (vida < 0) vida = 0;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public void mostrarEstado() {
        System.out.println(nombre + " - HP: " + vida + "/" + vidaMaxima);
        if (esJefe) {
            System.out.println("*** JEFE ***");
        }
    }

    public Item soltarBotin() {
        return LootTable.generarBotin(esJefe);
    }

    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public int getVelocidad() { return velocidad; }
    public String getDescripcion() { return descripcion; }
    public boolean isEsJefe() { return esJefe; }
}