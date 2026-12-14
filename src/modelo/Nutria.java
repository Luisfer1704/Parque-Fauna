package modelo;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;

public class Nutria extends Mamifero implements Caminante, Corredor, Nadador, Buceador {

    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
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
    public void emitirSonido() {
        System.out.println(getNombre() + " ha emitido un chillido.");
    }

    @Override
    public Nutria copia() {
        return new Nutria(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
