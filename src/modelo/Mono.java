package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Trepador;
import contratos.Volador;

public class Mono extends Mamifero implements Caminante, Corredor, Trepador {

    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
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
    public void trepar() {
        if(!gastarEnergia(12)){
            throw new IllegalArgumentException("Energia insuficiente para trepar.");
        }
        System.out.println(getNombre()+ " ha trepado. Energia actual: " + getEnergia());
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " ha emitido un chillido.");
    }

    @Override
    public Mono copia() {
        return new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void correr() {
        if(!gastarEnergia(20)){
            throw new IllegalArgumentException("Energia insuficiente para correr.");
        }
        System.out.println(getNombre()+ " ha corrido. Energia actual: " + getEnergia());
    }
}
