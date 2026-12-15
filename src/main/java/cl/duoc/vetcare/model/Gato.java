package cl.duoc.vetcare.model;

public class Gato extends Mascota {
    private boolean esIndoor;

    public Gato(String nombre, int edad, double peso, boolean esIndoor) {
        super(nombre, edad, peso);
        this.esIndoor = esIndoor;
    }

    @Override
    public double calcularCostoConsulta() {
        double base = 18000;
        return esIndoor ? base * 1.15 : base;
    }

    @Override
    public String getTipo() { return "Gato"; }
    public boolean isEsIndoor() { return esIndoor; }
}
