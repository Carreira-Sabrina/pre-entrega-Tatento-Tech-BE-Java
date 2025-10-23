package src.model;

public class Producto {
    private final int id;
    private String nombre;
    private double precio;
    private Categoria categoria;

    private static int contador = 1;

    //Constructor
    public Producto(String nombre, double precio, Categoria categoria){
        this.id = contador++;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    //Getters y setters

    public int getId(){
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Producto{");
        sb.append("id=").append(id);
        sb.append(", nombre=").append(nombre);
        sb.append(", precio=").append(precio);
        sb.append(", categoria=").append(categoria);
        sb.append('}');
        return sb.toString();
    }

}
