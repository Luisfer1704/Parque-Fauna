package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Delfin extends  Mamifero implements Buceador, Nadador {

    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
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
    public void nadar() {
        if(!gastarEnergia(10)){
            throw new IllegalArgumentException("Energia insuficiente para nadar");
        }
        System.out.println(getNombre() + " ha nadado. Energia actual: " + getEnergia());
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " ha emitido un silvidos y chasquidos.");
    }

    @Override
    public Delfin copia() {
        return new Delfin(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
