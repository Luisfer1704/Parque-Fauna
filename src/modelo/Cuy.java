package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Cuy extends Mamifero implements Caminante, Corredor {
    public Cuy(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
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
    public void emitirSonido() {
        System.out.println(getNombre() + " ha emitido un chillido.");
    }

    @Override
    public Cuy copia() {
        return new Cuy(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
