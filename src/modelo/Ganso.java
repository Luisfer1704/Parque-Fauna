package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Volador;

public class Ganso extends Ave implements Caminante, Volador, Nadador {
    public Ganso(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void caminar() {
        if(!gastarEnergia(5)){
            throw new IllegalArgumentException("Energia insuficiente para caminar.");
        }
        System.out.println(getNombre()+ " ha caminado. Energia actual: " + getEnergia());
    }

    @Override
    public void nadar() {
        if(!gastarEnergia(10)){
            throw new IllegalArgumentException("Energia insuficiente para nadar");
        }
        System.out.println(getNombre() + " ha nadado. Energia actual: " + getEnergia());
    }

    @Override
    public void volar() {
        if(!gastarEnergia(15)){
            throw new IllegalArgumentException("Energia insuficiente para volar.");
        }
        System.out.println(getNombre() + " ha volado, Energia actual: " + getEnergia());
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " ha emitido un graznido.");
    }

    @Override
    public Ganso copia() {
        return new Ganso(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }
}
