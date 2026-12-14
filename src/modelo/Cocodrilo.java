package modelo;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Nadador;

public class Cocodrilo extends Reptil implements Nadador, Buceador, Caminante {

    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, int temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, temperaturaCorporal);
    }

    @Override
    public void bucear() {
        if(!gastarEnergia(18)){
            throw new IllegalArgumentException("Energia insuficiente para bucear");
        }
        System.out.println(getNombre() + " ha buceado. Energia actual: " + getEnergia());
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
    public void emitirSonido() {
        System.out.println(getNombre() + " ha emitido un bramido.");
    }

    @Override
    public Cocodrilo copia() {
        return new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTemperaturaCorporal());
    }
}
