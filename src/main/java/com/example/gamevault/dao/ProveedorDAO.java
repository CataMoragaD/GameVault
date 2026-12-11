package com.example.gamevault.dao;

import com.example.gamevault.model.Proveedor;
import java.util.List;

public interface ProveedorDAO {
    void registrar(Proveedor p) throws PersistenciaExeption;
    List<Proveedor> listarTodos() throws PersistenciaExeption;
    Proveedor buscarPorNombreOCodigo(String texto) throws PersistenciaExeption;
}