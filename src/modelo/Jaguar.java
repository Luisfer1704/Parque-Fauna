package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;

public class Jaguar extends Mamifero implements Caminante, Corredor, Trepador, Nadador {

    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void caminar() {
        if(!gastarEnergia(5)){
            throw new IllegalArgumentException("Energia insuficiente para caminar.");
        }
        System.out.println(getNombre()+ " ha caminado. Energia actual: " + getEnergia());
    }

    @Override
    public void correr() {
        if(!gastarEnergia(20)){
            throw new IllegalArgumentException("Energia insuficiente para correr.");
        }
        System.out.println(getNombre()+ " ha corrido. Energia actual: " + getEnergia());
    }

    @Override
    public void nadar() {
        if(!gastarEnergia(10)){
            throw new IllegalArgumentException("Energia insuficiente para nadar");
        }
        System.out.println(getNombre() + " ha nadado. Energia actual: " + getEnergia());
    }

    @Override
    public void trepar() {
        if(!gastarEnergia(12)){
            throw new IllegalArgumentException("Energia insuficiente para trepar.");
        }
        System.out.println(getNombre()+ " ha trepado. Energia actual: " + getEnergia());
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " ha emitido un rugido.");
    }

    @Override
    public Jaguar copia() {
        return new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
