package com.example.gamevault.model;

public abstract class Videojuego implements Comercializable {
    private String codigo;
    private String titulo;
    private String plataforma;
    private String genero;
    private double precioBase;
    private String caratula;
    private String estado;
    private Proveedor proveedor;

    public Videojuego() {
        this.estado = "Disponible";
    }

    public Videojuego(String codigo, String titulo, String plataforma, String genero,
                      double precioBase, String caratula, String estado, Proveedor proveedor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.precioBase = precioBase;
        this.caratula = caratula;
        this.estado = (estado == null || estado.trim().isEmpty()) ? "Disponible" : estado;
        this.proveedor = proveedor;
    }

    public abstract double calcularPrecioFinal();

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }

    public String getCaratula() { return caratula; }
    public void setCaratula(String caratula) { this.caratula = caratula; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }
}