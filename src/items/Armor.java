package items;

public class Armor extends Item {
    private int defensa;

    public Armor(String nombre, String descripcion, int defensa) {
        super(nombre, descripcion);
        this.defensa = defensa;
    }

    @Override
    public void usar() {
        
    }

    public int getDefensa() {
        return defensa;
    }

    @Override
    public String toString() {
        return nombre + " (+" + defensa + " DEF) - " + descripcion;
    }
}