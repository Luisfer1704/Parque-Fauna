package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Koala extends Mamifero implements Caminante, Trepador {

    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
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
        System.out.println(getNombre() + " ha emitido un bramido.");
    }

    @Override
    public Koala copia() {
        return new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
