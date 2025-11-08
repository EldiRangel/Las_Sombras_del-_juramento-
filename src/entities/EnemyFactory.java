package entities;

import game.Utils;

public class EnemyFactory {
    
    public static Enemy crearEnemigo(int piso, int sala, boolean esJefeSala) {
        if (esJefeSala) {
            return crearJefe(piso);
        }
        
        
        if ((piso == 2 || piso == 3 || piso == 5 || piso == 6 || piso == 8) && Utils.probabilidad(15)) {
            return crearVendedor(piso);
        }
        
        
        return crearEnemigoNormal(piso);
    }

    private static Enemy crearEnemigoNormal(int piso) {
        int vidaBase = 30 + (piso * 15) + (Utils.generarNumero(1, 3) * 10);
        int ataqueBase = 8 + (piso * 3) + Utils.generarNumero(1, 5);
        int defensaBase = 5 + (piso * 2) + Utils.generarNumero(1, 3);
        int velocidadBase = 10 + (piso * 1) + Utils.generarNumero(1, 4);
        int experiencia = 20 + (piso * 10);
        int dinero = 10 + (piso * 5) + Utils.generarNumero(1, 10);
        
        String[] nombres = {
            "Guarda Espectral", "Espíritu de Hermano", "Eco del Pasado",
            "Asesino Ilusorio", "Guardian del Conocimiento", "Encarnación del Pecado",
            "Reflejo Sombrio", "Guarda del Trono"
        };
        
        String nombre = nombres[Utils.generarNumero(0, nombres.length-1)];
        String descripcion = "Enemigo del piso " + piso;
        
        return new Enemy(nombre, vidaBase, ataqueBase, defensaBase, velocidadBase, 
                        descripcion, false, experiencia, dinero);
    }

    private static Enemy crearVendedor(int piso) {
        
        if (Utils.probabilidad(50)) {
            return new Enemy("Mr. Sombra", 100, 5, 10, 15, 
                           "Un misterioso mercader que ofrece objetos valiosos", false, 0, 0);
        } else {
            int dineroRobado = 15 + (piso * 5);
            return new Enemy("Estafador", 60, 8, 5, 12, 
                           "Un estafador que intentará engañarte", false, 15, -dineroRobado);
        }
    }

    private static Enemy crearJefe(int piso) {
        int vidaJefe = 100 + (piso * 25);
        int ataqueJefe = 25 + (piso * 8);
        int defensaJefe = 15 + (piso * 5);
        int velocidadJefe = 20 + (piso * 3);
        int experienciaJefe = 100 + (piso * 50);
        int dineroJefe = 50 + (piso * 25);
        
        switch (piso) {
            case 3: 
                return new Enemy("Aprendiz Corrompido", vidaJefe, ataqueJefe, defensaJefe, velocidadJefe,
                    "Tu antiguo aprendiz, ahora consumido por la oscuridad", true, experienciaJefe, dineroJefe);
            case 7: 
                return new Enemy("Tu Sombra", vidaJefe + 50, ataqueJefe + 10, defensaJefe + 5, velocidadJefe + 5,
                    "Tu reflejo oscuro, todo lo que pudiste ser", true, experienciaJefe + 100, dineroJefe + 50);
            case 8: 
                return new Enemy("Maestro de la Orden", vidaJefe + 100, ataqueJefe + 15, defensaJefe + 10, velocidadJefe + 8,
                    "El verdadero traidor, maestro de la orden corrupta", true, experienciaJefe + 200, dineroJefe + 100);
            default: 
                return new Enemy("Guardián del Piso " + piso, vidaJefe, ataqueJefe, defensaJefe, velocidadJefe,
                    "Poderoso protector de este nivel", true, experienciaJefe, dineroJefe);
        }
    }
}