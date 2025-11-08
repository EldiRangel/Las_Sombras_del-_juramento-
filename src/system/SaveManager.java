package system;

import entities.Player;
import world.Dungeon;
import java.io.*;

public class SaveManager {
    private static final String ARCHIVO_GUARDADO = "partida_guardada.sav";

    public static void guardarPartida(Player jugador, Dungeon mazmorra) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_GUARDADO))) {
            
            oos.writeObject(jugador.getNombre());
            oos.writeInt(jugador.getVida());
            oos.writeInt(jugador.getVidaMaxima());
            oos.writeInt(jugador.getNivel());
            oos.writeInt(jugador.getExperiencia());
            oos.writeInt(jugador.getDinero());
            
            
            oos.writeInt(mazmorra.getPisoActualNumero());
            oos.writeInt(mazmorra.getSalaActual());
            
            System.out.println("Partida guardada correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar la partida: " + e.getMessage());
        }
    }

    public static boolean existePartidaGuardada() {
        return new File(ARCHIVO_GUARDADO).exists();
    }

    public static Object[] cargarPartida() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_GUARDADO))) {
            String nombre = (String) ois.readObject();
            int vida = ois.readInt();
            int vidaMaxima = ois.readInt();
            int nivel = ois.readInt();
            int experiencia = ois.readInt();
            int dinero = ois.readInt();
            int piso = ois.readInt();
            int sala = ois.readInt();
            
            
            Player jugador = new Player(nombre, vidaMaxima, 15, 10, 12);
            
            
            Dungeon mazmorra = new Dungeon();
            
            
            System.out.println("Partida cargada correctamente.");
            return new Object[]{jugador, mazmorra};
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar la partida: " + e.getMessage());
            return null;
        }
    }
}