package src.model;

public class Categoria {
    private final int id;
    private String nombre;

    private static int contador = 1;

    //Constructor
    public Categoria(String nombre){
        this.id = contador++;
        this.nombre = nombre;
    }

    //Getters y setters

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Categoria [id = " + id + ", nombre = " + nombre + "]";
    }
}
