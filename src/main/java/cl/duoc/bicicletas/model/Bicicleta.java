package cl.duoc.bicicletas.model;

import java.util.Locale;

public abstract class Bicicleta implements Tarifable {

    private long id;
    private String codigo;
    private String modelo;

    // Constructor para una bicicleta nueva (la base de datos asigna el id)
    protected Bicicleta(String codigo, String modelo) {
        setCodigo(codigo);
        setModelo(modelo);
    }

    // Constructor para una bicicleta leida desde la base de datos
    protected Bicicleta(long id, String codigo, String modelo) {
        this(codigo, modelo);
        setId(id);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser positivo.");
        }
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }
        this.codigo = codigo.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("El modelo es obligatorio.");
        }
        this.modelo = modelo.trim();
    }

    public abstract String getTipo();

    @Override
    public String getResultado() {
        return String.format(Locale.forLanguageTag("es-CL"), "$%,d/h", getTarifaPorHora());
    }
}