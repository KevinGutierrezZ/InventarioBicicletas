package cl.duoc.bicicletas.repository;

import cl.duoc.bicicletas.dao.BicicletaDAO;
import cl.duoc.bicicletas.dao.impl.BicicletaDAOImpl;
import cl.duoc.bicicletas.model.Bicicleta;

import java.util.List;

public class BicicletaRepository {

    private final BicicletaDAO bicicletaDAO;

    public BicicletaRepository() {
        this.bicicletaDAO = new BicicletaDAOImpl();
    }

    public void registrar(Bicicleta bicicleta) {

        if (bicicleta == null) {
            throw new IllegalArgumentException(
                    "La bicicleta no puede ser nula."
            );
        }

        Bicicleta existente = bicicletaDAO.buscarPorCodigo(
                bicicleta.getCodigo()
        );

        if (existente != null) {
            throw new IllegalArgumentException(
                    "Ya existe una bicicleta con ese código."
            );
        }

        bicicletaDAO.guardar(bicicleta);
    }

    public List<Bicicleta> listar() {
        return bicicletaDAO.listar();
    }

    public Bicicleta buscarPorCodigo(String codigo) {

        if (codigo == null || codigo.isBlank()) {
            return null;
        }

        return bicicletaDAO.buscarPorCodigo(codigo.trim());
    }

    public void actualizar(Bicicleta bicicleta) {
        if (bicicleta == null) {
            throw new IllegalArgumentException("La bicicleta no puede ser nula.");
        }

        Bicicleta existente = bicicletaDAO.buscarPorCodigo(bicicleta.getCodigo());

        if (existente != null && existente.getId() != bicicleta.getId()) {
            throw new IllegalArgumentException("Ya existe otra bicicleta con ese código.");
        }

        bicicletaDAO.actualizar(bicicleta);
    }

    public void eliminar(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }

        bicicletaDAO.eliminar(id);
    }
}