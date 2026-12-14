package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Pulpo extends Invertebrado implements Nadador, Buceador {

    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String estructuraSoporte) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, estructuraSoporte);
    }

    @Override
    public void bucear() {
        if(!gastarEnergia(18)){
            throw new IllegalArgumentException("Energia insuficiente para bucear");
        }
        System.out.println(getNombre() + " ha buceado. Energia actual: " + getEnergia());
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
        System.out.println(getNombre() + " no ha emitido ningún sonido. ");
    }

    @Override
    public Pulpo copia() {
        return new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEstructuraSoporte());
    }

}
