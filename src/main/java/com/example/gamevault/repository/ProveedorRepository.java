package com.example.gamevault.repository;

import com.example.gamevault.dao.ProveedorDAO;
import com.example.gamevault.dao.ProveedorDAOImpl;
import com.example.gamevault.dao.PersistenciaExeption;
import com.example.gamevault.model.Proveedor;
import java.util.List;

public class ProveedorRepository {
    private final ProveedorDAO dao;

    public ProveedorRepository() {
        this(new ProveedorDAOImpl());
    }

    public ProveedorRepository(ProveedorDAO dao) {
        this.dao = dao;
    }

    public void registrar(Proveedor p) throws PersistenciaExeption {
        dao.registrar(p);
    }

    public List<Proveedor> listarTodos() throws PersistenciaExeption {
        return dao.listarTodos();
    }

    public Proveedor buscarPorNombreOCodigo(String texto) throws PersistenciaExeption {
        return dao.buscarPorNombreOCodigo(texto);
    }
}
