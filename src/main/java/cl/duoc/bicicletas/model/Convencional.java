
package cl.duoc.bicicletas.model;

public class Convencional extends Bicicleta {

    private int marchas;

    public Convencional(String codigo, String modelo, int marchas) {
        super(codigo, modelo);
        setMarchas(marchas);
    }

    public Convencional(long id, String codigo, String modelo, int marchas) {
        super(id, codigo, modelo);
        setMarchas(marchas);
    }

    public int getMarchas() {
        return marchas;
    }

    public void setMarchas(int marchas) {
        if (marchas <= 0) {
            throw new IllegalArgumentException("Las marchas deben ser un número positivo.");
        }
        this.marchas = marchas;
    }

    @Override
    public String getTipo() {
        return "Convencional";
    }

    @Override
    public int getTarifaPorHora() {
        return 2000;
    }
}