package cl.duoc.bicicletas.dao;

import cl.duoc.bicicletas.model.Bicicleta;
import java.util.List;

public interface BicicletaDAO {

    void guardar(Bicicleta bicicleta);

    List<Bicicleta> listar();

    Bicicleta buscarPorCodigo(String codigo);

    void actualizar(Bicicleta bicicleta);

    void eliminar(long id);
}