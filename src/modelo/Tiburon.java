package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Tiburon extends Pez implements Nadador, Buceador {

    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoAgua);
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
        System.out.println(getNombre() + " no ha emitido ningun sonido.");
    }

    @Override
    public Tiburon copia() {
        return new Tiburon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoAgua());
    }
}
