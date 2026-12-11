package com.example.gamevault.model;

public class JuegoUsado extends Videojuego {
    private String condicion;
    private boolean cajaOriginal;

    public JuegoUsado() {}

    public JuegoUsado(String codigo, String titulo, String plataforma, String genero,
                      double precioBase, String caratula, String estado, Proveedor proveedor,
                      String condicion, boolean cajaOriginal) {
        super(codigo, titulo, plataforma, genero, precioBase, caratula, estado, proveedor);
        this.condicion = condicion;
        this.cajaOriginal = cajaOriginal;
    }

    @Override
    public double calcularPrecioFinal() {
        double descuento = 0.15;
        if ("Buena".equalsIgnoreCase(condicion)) {
            descuento = 0.25;
        } else if ("Regular".equalsIgnoreCase(condicion)) {
            descuento = 0.40;
        }
        if (!cajaOriginal) {
            descuento += 0.05;
        }
        return getPrecioBase() * (1.0 - descuento);
    }

    @Override
    public String obtenerFichaComercial() {
        String caja = cajaOriginal ? "Con caja original" : "Sin caja original";
        return String.format("%s [%s] | Usado - Condición %s (%s) | Estado: %s | Precio Final: $%,.0f",
                getTitulo(), getPlataforma(), condicion, caja, getEstado(), calcularPrecioFinal());
    }

    public String getCondicion() { return condicion; }
    public void setCondicion(String condicion) { this.condicion = condicion; }

    public boolean isCajaOriginal() { return cajaOriginal; }
    public void setCajaOriginal(boolean cajaOriginal) { this.cajaOriginal = cajaOriginal; }
}