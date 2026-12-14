package modelo;

import contratos.Caminante;

public class TortugaTerrestre extends Reptil implements Caminante {

    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, int temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, temperaturaCorporal);
    }

    @Override
    public void caminar() {
        if(!gastarEnergia(5)){
            throw new IllegalArgumentException("Energia insuficiente para caminar.");
        }
        System.out.println(getNombre()+ " ha caminado. Energia actual: " + getEnergia());
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " ha emitido un gruñido.");
    }

    @Override
    public TortugaTerrestre copia() {
        return new TortugaTerrestre(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTemperaturaCorporal());
    }
}
