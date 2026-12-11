package com.example.gamevault.dao;

public class PersistenciaExeption extends Exception {
    public PersistenciaExeption(String message) {
        super(message);
    }

    public PersistenciaExeption(String message, Throwable cause) {
        super(message, cause);
    }
}