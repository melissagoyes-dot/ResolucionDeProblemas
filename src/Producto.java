// Guarda los atributos de un producto de la ferretería.
public class Producto {
    private String nombre;
    private int cantidad;
    private double costo;
    private String vencimiento;

    public Producto(String nombre, int cantidad, double costo, String vencimiento) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.costo = costo;
        this.vencimiento = vencimiento;
    }
    // Los getters leen los datos y los setters permiten cambiarlos.
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public String getVencimiento() {
        return vencimiento;
    }

    public void setVencimiento(String vencimiento) {
        this.vencimiento = vencimiento;
    }
}