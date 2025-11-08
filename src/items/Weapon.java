package items;

public class Weapon extends Item {
    private int ataque;
    private int velocidad;

    public Weapon(String nombre, String descripcion, int ataque, int velocidad) {
        super(nombre, descripcion);
        this.ataque = ataque;
        this.velocidad = velocidad;
    }

    @Override
    public void usar() {
       
    }

    public int getAtaque() {
        return ataque;
    }

    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public String toString() {
        return nombre + " (+" + ataque + " ATQ, +" + velocidad + " VEL) - " + descripcion;
    }
}