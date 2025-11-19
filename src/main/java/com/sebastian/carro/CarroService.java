package com.sebastian.carro;

public class CarroService {
// Agregar ams carros
    private CarroRepository repo = new CarroRepository();

    public void crearCarro(String placa, String marca, String modelo, int anio, double precio, String tipo) {
        Carro carro = new Carro(placa, marca, modelo, anio, precio, tipo);
        repo.agregar(carro);
    }
// visualizacion de los carros
    public void listarCarros() {
        for (Carro c : repo.listar()) {
            System.out.println(c);
        }
    }

    public void eliminarCarro(int index) {
        repo.eliminar(index);
    }
}
