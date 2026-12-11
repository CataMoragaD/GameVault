package com.example.gamevault.model;

public class JuegoNuevo extends Videojuego {
    private String edicion;
    private int garantia;

    public JuegoNuevo() {}

    public JuegoNuevo(String codigo, String titulo, String plataforma, String genero,
                      double precioBase, String caratula, String estado, Proveedor proveedor,
                      String edicion, int garantia) {
        super(codigo, titulo, plataforma, genero, precioBase, caratula, estado, proveedor);
        this.edicion = edicion;
        this.garantia = garantia;
    }

    @Override
    public double calcularPrecioFinal() {
        if ("Deluxe".equalsIgnoreCase(edicion)) {
            return getPrecioBase() * 1.20;
        } else if ("Coleccionista".equalsIgnoreCase(edicion)) {
            return getPrecioBase() * 1.40;
        }
        return getPrecioBase();
    }

    @Override
    public String obtenerFichaComercial() {
        return String.format("%s [%s] | Nuevo - Edición %s (Garantía: %d meses) | Estado: %s | Precio Final: $%,.0f",
                getTitulo(), getPlataforma(), edicion, garantia, getEstado(), calcularPrecioFinal());
    }

    public String getEdicion() { return edicion; }
    public void setEdicion(String edicion) { this.edicion = edicion; }

    public int getGarantia() { return garantia; }
    public void setGarantia(int garantia) { this.garantia = garantia; }
}