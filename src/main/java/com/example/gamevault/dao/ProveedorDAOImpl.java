package com.example.gamevault.dao;

import com.example.gamevault.conexion.ConexionBD;
import com.example.gamevault.model.Proveedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAOImpl implements ProveedorDAO {

    @Override
    public void registrar(Proveedor p) throws PersistenciaExeption {
        String sql = "INSERT INTO proveedor (codigo_proveedor, nombre_comercial, telefono) VALUES (?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getCodigoProveedor());
            ps.setString(2, p.getNombreComercial());
            ps.setString(3, p.getTelefono());
            if (ps.executeUpdate() != 1) {
                throw new PersistenciaExeption("La operación no afectó exactamente un registro.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new PersistenciaExeption("El código o nombre del proveedor ya existe.", e);
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error al registrar proveedor: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Proveedor> listarTodos() throws PersistenciaExeption {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM proveedor ORDER BY nombre_comercial";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Proveedor(
                        rs.getString("codigo_proveedor"),
                        rs.getString("nombre_comercial"),
                        rs.getString("telefono")
                ));
            }
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error al listar proveedores: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Proveedor buscarPorNombreOCodigo(String texto) throws PersistenciaExeption {
        String sql = "SELECT * FROM proveedor WHERE LOWER(nombre_comercial) = LOWER(?) OR LOWER(codigo_proveedor) = LOWER(?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, texto.trim());
            ps.setString(2, texto.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Proveedor(
                            rs.getString("codigo_proveedor"),
                            rs.getString("nombre_comercial"),
                            rs.getString("telefono")
                    );
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error al buscar proveedor: " + e.getMessage(), e);
        }
        return null;
    }
}