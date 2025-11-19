package com.sebastian.carro;

import java.util.ArrayList;
import java.util.List;

public class CarroRepository {

    private List<Carro> carros = new ArrayList<>();

    public void agregar(Carro carro) {
        carros.add(carro);
    }

    public List<Carro> listar() {
        return carros;
    }

    public void eliminar(int index) {
        if (index >= 0 && index < carros.size()) {
            carros.remove(index);
        }
    }
}
