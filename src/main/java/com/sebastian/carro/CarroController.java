package com.sebastian.carro;

public class CarroController {
// servicio de los carros
    private CarroService service = new CarroService();

    public void crearCarro(String placa, String marca, String modelo, int anio, double precio, String tipo) {
        service.crearCarro(placa, marca, modelo, anio, precio, tipo);
    }

    public void listarCarros() {
        service.listarCarros();
    }
// formas de editar los carros
    public void eliminarCarro(int index) {
        service.eliminarCarro(index);
    }
}
