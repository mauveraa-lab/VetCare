package cl.duoc.vetcare.model;

public abstract class Mascota {
    private int id;
    private String nombre;
    private int edad;
    private double peso;

    public Mascota(String nombre, int edad, double peso) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (edad < 0 || edad > 30) {
            throw new IllegalArgumentException("La edad debe estar entre 0 y 30 años.");
        }
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }

    public abstract double calcularCostoConsulta();
    public double calcularCostoConsulta(double porcentajeDescuento) {
        if (porcentajeDescuento < 0 || porcentajeDescuento > 1){
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 1");
        }
        double costo = calcularCostoConsulta();
        return costo - (costo * porcentajeDescuento);
    }
    public abstract String getTipo();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public double getPeso() { return peso; }
}