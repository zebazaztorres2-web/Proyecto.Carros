package com.sebastian.carro;

public class Carro {
// Datos que llevara el carro
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private double precio;
    private String tipo;

    public Carro(String placa, String marca, String modelo, int anio, double precio, String tipo) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        this.tipo = tipo;
    }
// Clase que representa un carro dentro del sistema
    @Override
    public String toString() {
        return "Placa: " + placa +
                ", Marca: " + marca +
                ", Modelo: " + modelo +
                ", Año: " + anio +
                ", Precio: " + precio +
                ", Tipo: " + tipo;
    }
}
