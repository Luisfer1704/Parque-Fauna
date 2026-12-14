package modelo;

public abstract class Reptil extends Animal {
    private int temperaturaCorporal;

    public Reptil(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, int temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTemperaturaCorporal(temperaturaCorporal);
    }

    public int getTemperaturaCorporal() {
        return temperaturaCorporal;
    }

    public void setTemperaturaCorporal(int temperaturaCorporal) {
        if(temperaturaCorporal <= 0){
            throw new IllegalArgumentException("La temperatura corporal debe ser mayor a cero.");
        }
        this.temperaturaCorporal = temperaturaCorporal;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Reptil";
    }
}
