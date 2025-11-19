package com.sebastian.carro;

public class App {
    public static void main(String[] args) {

        CarroController controller = new CarroController();

        controller.crearCarro("ABC123", "Toyota", "Corolla", 2019, 35000, "Sedan");
        controller.crearCarro("XYZ987", "Honda", "Civic", 2020, 22000, "Sedan");

        System.out.println("Lista de carros:");
        controller.listarCarros();

        controller.eliminarCarro(0);

        System.out.println("\nLista después de eliminar:");
        controller.listarCarros();
    }
}
