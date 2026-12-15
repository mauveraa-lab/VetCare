package cl.duoc.vetcare.model;

public class Perro extends Mascota implements Vacunable {
    private String raza;
    private boolean vacunaAntirrabica;

    public Perro(String nombre, int edad, double peso, String raza, boolean vacunaAntirrabica) {
        super(nombre, edad, peso);
        if (raza == null || raza.isBlank()) {
            throw new IllegalArgumentException("La raza es obligatoria para un perro.");
        }
        this.raza = raza;
        this.vacunaAntirrabica = vacunaAntirrabica;
    }

    @Override
    public double calcularCostoConsulta() {
        double base = 20000;
        if (getPeso() > 25.0){
            base += base * 0.20;
        }if (!vacunaAntirrabica){
            base += 5000;
        }
        return base;

    }



    @Override
    public String getTipo() { return "Perro"; }
    public String getRaza() { return raza; }
    @Override
    public boolean isVacunaAntirrabica() { return vacunaAntirrabica; }
}