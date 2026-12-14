package cl.duoc.bicicletas.model;

public class Electrica extends Bicicleta {

    private int autonomiaKm;

    public Electrica(String codigo, String modelo, int autonomiaKm) {
        super(codigo, modelo);
        setAutonomiaKm(autonomiaKm);
    }

    public Electrica(long id, String codigo, String modelo, int autonomiaKm) {
        super(id, codigo, modelo);
        setAutonomiaKm(autonomiaKm);
    }

    public int getAutonomiaKm() {
        return autonomiaKm;
    }

    public void setAutonomiaKm(int autonomiaKm) {
        if (autonomiaKm <= 0) {
            throw new IllegalArgumentException("La autonomía debe ser un número positivo.");
        }
        this.autonomiaKm = autonomiaKm;
    }

    @Override
    public String getTipo() {
        return "ELECTRICA";
    }

    @Override
    public int getTarifaPorHora() {
        return 3000;
    }
}
