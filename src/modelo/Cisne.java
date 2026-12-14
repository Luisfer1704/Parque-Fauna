package modelo;

import contratos.Caminante;
import contratos.Volador;

public class Cisne extends Ave implements Volador, Caminante {


    public Cisne(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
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
    public void volar() {
        if(!gastarEnergia(15)){
            throw new IllegalArgumentException("Energia insuficiente para volar.");
        }
        System.out.println(getNombre() + "ha volado, Energia actual: " + getEnergia());
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " ha emitido un graznido.");
    }

    @Override
    public Cisne copia() {
        return new Cisne(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }
}
