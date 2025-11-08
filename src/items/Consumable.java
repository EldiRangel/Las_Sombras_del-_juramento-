package items;

public class Consumable extends Item {
    private int efecto;
    private int cantidad;

    public Consumable(String nombre, String descripcion, int efecto, int cantidad) {
        super(nombre, descripcion);
        this.efecto = efecto;
        this.cantidad = cantidad;
    }

    @Override
    public void usar() {
        
    }

    public int getEfecto() {
        return efecto;
    }

    @Override
    public String toString() {
        return nombre + " (" + cantidad + " usos) - " + descripcion;
    }
}