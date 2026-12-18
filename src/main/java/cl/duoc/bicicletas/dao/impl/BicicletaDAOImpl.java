package cl.duoc.bicicletas.dao.impl;

import cl.duoc.bicicletas.dao.BicicletaDAO;
import cl.duoc.bicicletas.database.Conexion;
import cl.duoc.bicicletas.exception.PersistenciaException;
import cl.duoc.bicicletas.model.Bicicleta;
import cl.duoc.bicicletas.model.Convencional;
import cl.duoc.bicicletas.model.Electrica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BicicletaDAOImpl implements BicicletaDAO {

    @Override
    public void guardar(Bicicleta bicicleta) {

        String sql = """
            INSERT INTO BICICLETAS
            (ID, CODIGO, MODELO, TIPO, MARCHAS, AUTONOMIA_KM)
            VALUES
            (SEQ_BICICLETAS.NEXTVAL, ?, ?, ?, ?, ?)
            """;

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, bicicleta.getCodigo());
            sentencia.setString(2, bicicleta.getModelo());
            sentencia.setString(3, bicicleta.getTipo());

            if (bicicleta instanceof Convencional convencional) {
                sentencia.setInt(4, convencional.getMarchas());
                sentencia.setNull(5, java.sql.Types.INTEGER);

            } else if (bicicleta instanceof Electrica electrica) {
                sentencia.setNull(4, java.sql.Types.INTEGER);
                sentencia.setInt(5, electrica.getAutonomiaKm());

            } else {
                throw new IllegalArgumentException("Tipo de bicicleta no reconocido.");
            }

            int filasAfectadas = sentencia.executeUpdate();

            if (filasAfectadas == 0) {
                throw new PersistenciaException(
                        "No se pudo guardar la bicicleta."
                );
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar la bicicleta.", e);
        }
    }

    @Override
    public List<Bicicleta> listar() {

        List<Bicicleta> bicicletas = new ArrayList<>();

        String sql = """
            SELECT ID, CODIGO, MODELO, TIPO, MARCHAS, AUTONOMIA_KM
            FROM BICICLETAS
            ORDER BY ID
            """;

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                long id = resultado.getLong("ID");
                String codigo = resultado.getString("CODIGO");
                String modelo = resultado.getString("MODELO");
                String tipo = resultado.getString("TIPO");

                if ("CONVENCIONAL".equals(tipo)) {

                    int marchas = resultado.getInt("MARCHAS");

                    bicicletas.add(
                            new Convencional(id, codigo, modelo, marchas)
                    );

                } else if ("ELECTRICA".equals(tipo)) {

                    int autonomia = resultado.getInt("AUTONOMIA_KM");

                    bicicletas.add(
                            new Electrica(id, codigo, modelo, autonomia)
                    );

                } else {
                    throw new PersistenciaException(
                            "Se encontró un tipo de bicicleta desconocido: " + tipo
                    );
                }
            }

            return bicicletas;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar las bicicletas.", e);
        }
    }

    @Override
    public Bicicleta buscarPorCodigo(String codigo) {

        if (codigo == null || codigo.isBlank()) {
            return null;
        }

        String sql = """
            SELECT ID, CODIGO, MODELO, TIPO, MARCHAS, AUTONOMIA_KM
            FROM BICICLETAS
            WHERE UPPER(CODIGO) = UPPER(?)
            """;

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, codigo.trim());

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {

                    long id = resultado.getLong("ID");
                    String codigoEncontrado = resultado.getString("CODIGO");
                    String modelo = resultado.getString("MODELO");
                    String tipo = resultado.getString("TIPO");

                    if ("CONVENCIONAL".equals(tipo)) {

                        int marchas = resultado.getInt("MARCHAS");

                        return new Convencional(
                                id, codigoEncontrado, modelo, marchas
                        );

                    } else if ("ELECTRICA".equals(tipo)) {

                        int autonomia = resultado.getInt("AUTONOMIA_KM");

                        return new Electrica(
                                id, codigoEncontrado, modelo, autonomia
                        );
                    }

                    throw new PersistenciaException(
                            "Tipo de bicicleta desconocido: " + tipo
                    );
                }

                return null;

            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al buscar la bicicleta por código.", e
            );
        }
    }

    @Override
    public Bicicleta buscarPorCodigo(String codigo, String tipo) {

        if (codigo == null || codigo.isBlank()
                || tipo == null || tipo.isBlank()) {
            return null;
        }

        Bicicleta bicicleta = buscarPorCodigo(codigo);

        if (bicicleta != null
                && bicicleta.getTipo().equalsIgnoreCase(tipo.trim())) {
            return bicicleta;
        }

        return null;
    }

    @Override
    public void actualizar(Bicicleta bicicleta) {

        String sql = """
            UPDATE BICICLETAS
            SET CODIGO = ?,
                MODELO = ?,
                TIPO = ?,
                MARCHAS = ?,
                AUTONOMIA_KM = ?
            WHERE ID = ?
            """;

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, bicicleta.getCodigo());
            sentencia.setString(2, bicicleta.getModelo());
            sentencia.setString(3, bicicleta.getTipo());

            if (bicicleta instanceof Convencional convencional) {

                sentencia.setInt(4, convencional.getMarchas());
                sentencia.setNull(5, java.sql.Types.INTEGER);

            } else if (bicicleta instanceof Electrica electrica) {

                sentencia.setNull(4, java.sql.Types.INTEGER);
                sentencia.setInt(5, electrica.getAutonomiaKm());

            } else {
                throw new IllegalArgumentException(
                        "Tipo de bicicleta no reconocido."
                );
            }

            sentencia.setLong(6, bicicleta.getId());

            int filasAfectadas = sentencia.executeUpdate();

            if (filasAfectadas == 0) {
                throw new PersistenciaException(
                        "No se encontró la bicicleta que se desea actualizar."
                );
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al actualizar la bicicleta.", e
            );
        }
    }

    @Override
    public void eliminar(long id) {

        String sql = """
            DELETE FROM BICICLETAS
            WHERE ID = ?
            """;

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setLong(1, id);

            int filasAfectadas = sentencia.executeUpdate();

            if (filasAfectadas == 0) {
                throw new PersistenciaException(
                        "No se encontró la bicicleta que se desea eliminar."
                );
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al eliminar la bicicleta.", e
            );
        }
    }

}