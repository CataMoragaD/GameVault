package com.example.gamevault.dao;

import com.example.gamevault.model.Videojuego;
import java.util.List;

public interface VideojuegoDAO {
    void registrar(Videojuego v) throws PersistenciaExeption;
    void actualizar(Videojuego v) throws PersistenciaExeption;
    void eliminar(String codigo) throws PersistenciaExeption;
    List<Videojuego> listarTodos() throws PersistenciaExeption;
}