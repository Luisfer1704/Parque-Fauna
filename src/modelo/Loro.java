package modelo;

import contratos.Caminante;
import contratos.Trepador;
import contratos.Volador;

public class Loro extends Ave implements Caminante, Volador, Trepador {

    public Loro(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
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
    public void trepar() {
        if(!gastarEnergia(12)){
            throw new IllegalArgumentException("Energia insuficiente para trepar.");
        }
        System.out.println(getNombre()+ " ha trepado. Energia actual: " + getEnergia());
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
    public Loro copia() {
        return new Loro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }
}
