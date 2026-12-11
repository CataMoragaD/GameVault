package com.example.gamevault.model;

public class Proveedor {
    private String codigoProveedor;
    private String nombreComercial;
    private String telefono;

    public Proveedor() {}

    public Proveedor(String codigoProveedor, String nombreComercial, String telefono) {
        this.codigoProveedor = codigoProveedor;
        this.nombreComercial = nombreComercial;
        this.telefono = telefono;
    }

    public String getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(String codigoProveedor) { this.codigoProveedor = codigoProveedor; }

    public String getNombreComercial() { return nombreComercial; }
    public void setNombreComercial(String nombreComercial) { this.nombreComercial = nombreComercial; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return nombreComercial + " (" + codigoProveedor + ")";
    }
}