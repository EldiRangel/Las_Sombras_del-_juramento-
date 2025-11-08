package world;

import entities.Enemy;
import entities.EnemyFactory;

public class Floor {
    private int numero;
    private String nombre;
    private Room[] salas;
    private Enemy jefe;

    public Floor(int numero) {
        this.numero = numero;
        this.nombre = game.Story.getNombrePiso(numero);
        this.salas = new Room[5];
        inicializarSalas();
        this.jefe = EnemyFactory.crearEnemigo(numero, 5, true);
    }

    private void inicializarSalas() {
        for (int i = 0; i < 5; i++) {
            boolean esJefe = (i == 4); 
            Enemy enemigo = null;
            
            if (game.Utils.probabilidad(60) || esJefe) {
                enemigo = EnemyFactory.crearEnemigo(numero, i + 1, esJefe);
            }
            
            salas[i] = new Room("Sala " + (i + 1), enemigo);
        }
    }

    public Room getSala(int indice) {
        if (indice >= 0 && indice < salas.length) {
            return salas[indice];
        }
        return null;
    }

    
    public int getNumero() { return numero; }
    public String getNombre() { return nombre; }
    public Enemy getJefe() { return jefe; }
}