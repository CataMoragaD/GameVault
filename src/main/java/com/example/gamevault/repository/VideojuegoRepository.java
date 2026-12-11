package com.example.gamevault.repository;

import com.example.gamevault.dao.VideojuegoDAO;
import com.example.gamevault.dao.VideojuegoDAOImpl;
import com.example.gamevault.dao.PersistenciaExeption;
import com.example.gamevault.model.Videojuego;
import java.util.List;

public class VideojuegoRepository {
    private final VideojuegoDAO dao;

    public VideojuegoRepository() {
        this(new VideojuegoDAOImpl());
    }

    public VideojuegoRepository(VideojuegoDAO dao) {
        this.dao = dao;
    }

    public void registrar(Videojuego v) throws PersistenciaExeption {
        dao.registrar(v);
    }

    public void actualizar(Videojuego v) throws PersistenciaExeption {
        dao.actualizar(v);
    }

    public void eliminar(String codigo) throws PersistenciaExeption {
        dao.eliminar(codigo);
    }

    public List<Videojuego> listarTodos() throws PersistenciaExeption {
        return dao.listarTodos();
    }
}
