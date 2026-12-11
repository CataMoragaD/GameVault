package com.example.gamevault.dao;

import com.example.gamevault.conexion.ConexionBD;
import com.example.gamevault.model.JuegoNuevo;
import com.example.gamevault.model.JuegoUsado;
import com.example.gamevault.model.Proveedor;
import com.example.gamevault.model.Videojuego;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VideojuegoDAOImpl implements VideojuegoDAO {

    @Override
    public void registrar(Videojuego v) throws PersistenciaExeption {
        String sql = "INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, " +
                "estado, codigo_proveedor, edicion, garantia, condicion, caja_original) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            llenarStatement(ps, v);
            if (ps.executeUpdate() != 1) {
                throw new PersistenciaExeption("La operación no afectó exactamente un registro.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new PersistenciaExeption("El código '" + v.getCodigo() + "' ya existe o el proveedor no es válido.", e);
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error al registrar videojuego: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Videojuego v) throws PersistenciaExeption {
        String sql = "UPDATE videojuego SET titulo=?, plataforma=?, genero=?, precio_base=?, caratula=?, " +
                "estado=?, codigo_proveedor=?, edicion=?, garantia=?, condicion=?, caja_original=? " +
                "WHERE codigo=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getTitulo());
            ps.setString(2, v.getPlataforma());
            ps.setString(3, v.getGenero());
            ps.setDouble(4, v.getPrecioBase());
            ps.setString(5, v.getCaratula());
            ps.setString(6, v.getEstado());
            ps.setString(7, v.getProveedor().getCodigoProveedor());

            if (v instanceof JuegoNuevo) {
                JuegoNuevo jn = (JuegoNuevo) v;
                ps.setString(8, jn.getEdicion());
                ps.setInt(9, jn.getGarantia());
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.BOOLEAN);
            } else if (v instanceof JuegoUsado) {
                JuegoUsado ju = (JuegoUsado) v;
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.INTEGER);
                ps.setString(10, ju.getCondicion());
                ps.setBoolean(11, ju.isCajaOriginal());
            }
            ps.setString(12, v.getCodigo());
            if (ps.executeUpdate() != 1) {
                throw new PersistenciaExeption("La operación no afectó exactamente un registro.");
            }
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error al actualizar videojuego: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaExeption {
        String sql = "DELETE FROM videojuego WHERE codigo=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            if (ps.executeUpdate() != 1) {
                throw new PersistenciaExeption("La operación no afectó exactamente un registro.");
            }
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error al eliminar videojuego: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Videojuego> listarTodos() throws PersistenciaExeption {
        List<Videojuego> lista = new ArrayList<>();
        String sql = "SELECT v.*, p.nombre_comercial, p.telefono " +
                "FROM videojuego v INNER JOIN proveedor p ON v.codigo_proveedor = p.codigo_proveedor " +
                "ORDER BY v.codigo";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Proveedor prov = new Proveedor(
                        rs.getString("codigo_proveedor"),
                        rs.getString("nombre_comercial"),
                        rs.getString("telefono")
                );
                String codigo = rs.getString("codigo");
                String titulo = rs.getString("titulo");
                String plataforma = rs.getString("plataforma");
                String genero = rs.getString("genero");
                double precioBase = rs.getDouble("precio_base");
                String caratula = rs.getString("caratula");
                String estado = rs.getString("estado");

                if (codigo.startsWith("NEW-")) {
                    lista.add(new JuegoNuevo(codigo, titulo, plataforma, genero, precioBase,
                            caratula, estado, prov, rs.getString("edicion"), rs.getInt("garantia")));
                } else {
                    lista.add(new JuegoUsado(codigo, titulo, plataforma, genero, precioBase,
                            caratula, estado, prov, rs.getString("condicion"), rs.getBoolean("caja_original")));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error al listar videojuegos: " + e.getMessage(), e);
        }
        return lista;
    }

    private void llenarStatement(PreparedStatement ps, Videojuego v) throws SQLException {
        ps.setString(1, v.getCodigo());
        ps.setString(2, v.getTitulo());
        ps.setString(3, v.getPlataforma());
        ps.setString(4, v.getGenero());
        ps.setDouble(5, v.getPrecioBase());
        ps.setString(6, v.getCaratula());
        ps.setString(7, v.getEstado());
        ps.setString(8, v.getProveedor().getCodigoProveedor());

        if (v instanceof JuegoNuevo) {
            JuegoNuevo jn = (JuegoNuevo) v;
            ps.setString(9, jn.getEdicion());
            ps.setInt(10, jn.getGarantia());
            ps.setNull(11, Types.VARCHAR);
            ps.setNull(12, Types.BOOLEAN);
        } else if (v instanceof JuegoUsado) {
            JuegoUsado ju = (JuegoUsado) v;
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.INTEGER);
            ps.setString(11, ju.getCondicion());
            ps.setBoolean(12, ju.isCajaOriginal());
        }
    }
}