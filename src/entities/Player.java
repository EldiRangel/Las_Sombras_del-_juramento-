package entities;

import items.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Player {
    private String nombre;
    private int vida;
    private int vidaMaxima;
    private int ataque;
    private int defensa;
    private int velocidad;
    private int nivel;
    private int experiencia;
    private int experienciaSiguienteNivel;
    private int dinero;
    private List<Item> inventario;
    private Weapon armaEquipada;
    private Armor armaduraEquipada;
    private Scanner scanner;

    public Player(String nombre, int vida, int ataque, int defensa, int velocidad) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.velocidad = velocidad;
        this.nivel = 1;
        this.experiencia = 0;
        this.experienciaSiguienteNivel = 100;
        this.dinero = 50;
        this.inventario = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        
        inventario.add(new Consumable("Poción de Vida", "Restaura 30 HP", 30, 2));
        inventario.add(new Weapon("Espada Rota", "Una espada oxidada", 5, 0));
    }

    public void ganarExperiencia(int exp) {
        experiencia += exp;
        System.out.println("¡Ganaste " + exp + " puntos de experiencia!");
        
        while (experiencia >= experienciaSiguienteNivel) {
            subirNivel();
        }
    }

    public void ganarDinero(int cantidad) {
        dinero += cantidad;
        System.out.println("¡Obtienes " + cantidad + " monedas!");
    }

    public boolean gastarDinero(int cantidad) {
        if (dinero >= cantidad) {
            dinero -= cantidad;
            return true;
        }
        return false;
    }

    private void subirNivel() {
        nivel++;
        experiencia -= experienciaSiguienteNivel;
        experienciaSiguienteNivel = (int)(experienciaSiguienteNivel * 1.5);
        
        int vidaAnterior = vidaMaxima;
        int ataqueAnterior = ataque;
        int defensaAnterior = defensa;
        int velocidadAnterior = velocidad;
        
        vidaMaxima += 15;
        vida = vidaMaxima;
        ataque += 3;
        defensa += 2;
        velocidad += 2;
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║           ¡HAS SUBIDO DE NIVEL!        ║");
        System.out.println("║                Nivel " + nivel + "                  ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ Vida: " + vidaAnterior + " → " + vidaMaxima + "                   ║");
        System.out.println("║ Ataque: " + ataqueAnterior + " → " + ataque + "                     ║");
        System.out.println("║ Defensa: " + defensaAnterior + " → " + defensa + "                     ║");
        System.out.println("║ Velocidad: " + velocidadAnterior + " → " + velocidad + "                   ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void recibirDano(int dano) {
        vida -= dano;
        if (vida < 0) vida = 0;
    }

    public void curar(int cantidad) {
        vida += cantidad;
        if (vida > vidaMaxima) vida = vidaMaxima;
    }

    public int calcularDano(Enemy enemigo) {
        int ataqueTotal = getAtaque();
        int defensaEnemigo = enemigo.getDefensa();
        
        int danoBase = ataqueTotal - (defensaEnemigo / 3);
        danoBase = Math.max(danoBase, 1);
        
        double variacion = 0.85 + (Math.random() * 0.15);
        int danoVariado = (int)(danoBase * variacion);
        
        if (Math.random() < 0.0625) {
            System.out.println("¡GOLPE CRÍTICO!");
            danoVariado *= 2;
        }
        
        return Math.max(danoVariado, 1);
    }

    public void usarObjeto() {
        if (inventario.isEmpty()) {
            System.out.println("Tu inventario está vacío.");
            return;
        }

        System.out.println("\n--- INVENTARIO ---");
        for (int i = 0; i < inventario.size(); i++) {
            System.out.println((i + 1) + ". " + inventario.get(i));
        }

        System.out.print("Elige un objeto (0 para cancelar): ");
        try {
            String entrada = scanner.nextLine();
            int eleccion = Integer.parseInt(entrada) - 1;
            
            if (eleccion == -1) return;
            
            if (eleccion >= 0 && eleccion < inventario.size()) {
                Item item = inventario.get(eleccion);
                
                if (item instanceof Consumable) {
                    Consumable consumible = (Consumable) item;
                    curar(consumible.getEfecto());
                    System.out.println("Usaste " + item.getNombre() + ". Restauraste " + consumible.getEfecto() + " HP.");
                    inventario.remove(eleccion);
                    
                } else if (item instanceof Weapon) {
                    equiparArma((Weapon) item);
                    
                } else if (item instanceof Armor) {
                    equiparArmadura((Armor) item);
                }
            } else {
                System.out.println("Opción no válida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada no válida. Debes ingresar un número.");
        }
    }

    private void equiparArma(Weapon arma) {
        if (armaEquipada != null) {
            inventario.add(armaEquipada);
            System.out.println("Has desequipado: " + armaEquipada.getNombre());
        }
        armaEquipada = arma;
        inventario.remove(arma);
        System.out.println("Has equipado: " + arma.getNombre());
        System.out.println("Ataque total: " + getAtaque());
    }

    private void equiparArmadura(Armor armadura) {
        if (armaduraEquipada != null) {
            inventario.add(armaduraEquipada);
            System.out.println("Has desequipado: " + armaduraEquipada.getNombre());
        }
        armaduraEquipada = armadura;
        inventario.remove(armadura);
        System.out.println("Has equipado: " + armadura.getNombre());
        System.out.println("Defensa total: " + getDefensa());
    }

    public void descansar() {
        int curacion = 25 + (nivel * 5);
        curar(curacion);
        System.out.println("Descansas y recuperas " + curacion + " HP.");
        System.out.println("Vida actual: " + vida + "/" + vidaMaxima);
    }

    public void mostrarInventario() {
        System.out.println("\n--- EQUIPO ---");
        System.out.println("Arma: " + (armaEquipada != null ? armaEquipada : "Ninguna"));
        System.out.println("Armadura: " + (armaduraEquipada != null ? armaduraEquipada : "Ninguna"));
        
        System.out.println("\n--- INVENTARIO ---");
        if (inventario.isEmpty()) {
            System.out.println("Vacío");
        } else {
            for (int i = 0; i < inventario.size(); i++) {
                System.out.println((i + 1) + ". " + inventario.get(i));
            }
        }
        
        System.out.println("\n--- ESTADÍSTICAS ---");
        System.out.println("Nivel: " + nivel);
        System.out.println("Experiencia: " + experiencia + "/" + experienciaSiguienteNivel);
        System.out.println("Dinero: " + dinero + " monedas");
        System.out.println("Vida: " + vida + "/" + vidaMaxima);
        System.out.println("Ataque: " + getAtaque());
        System.out.println("Defensa: " + getDefensa());
        System.out.println("Velocidad: " + getVelocidad());
    }

    public void agregarItem(Item item) {
        inventario.add(item);
        System.out.println("Has obtenido: " + item.getNombre());
    }

    public int getAtaque() {
        int ataqueBase = ataque;
        if (armaEquipada != null) {
            ataqueBase += armaEquipada.getAtaque();
        }
        return ataqueBase;
    }

    public int getDefensa() {
        int defensaBase = defensa;
        if (armaduraEquipada != null) {
            defensaBase += armaduraEquipada.getDefensa();
        }
        return defensaBase;
    }

    public int getVelocidad() {
        int velocidadBase = velocidad;
        if (armaEquipada != null) {
            velocidadBase += armaEquipada.getVelocidad();
        }
        return velocidadBase;
    }

    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getNivel() { return nivel; }
    public int getExperiencia() { return experiencia; }
    public int getExperienciaSiguienteNivel() { return experienciaSiguienteNivel; }
    public int getDinero() { return dinero; }
    public List<Item> getInventario() { return inventario; }
}