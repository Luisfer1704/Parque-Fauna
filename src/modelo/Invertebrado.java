package modelo;

public abstract class Invertebrado extends Animal {
    private String estructuraSoporte;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String estructuraSoporte) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setEstructuraSoporte(estructuraSoporte);
    }

    public String getEstructuraSoporte() {
        return estructuraSoporte;
    }

    public void setEstructuraSoporte(String estructuraSoporte) {
        if(estructuraSoporte == null || estructuraSoporte.isEmpty()){
            throw new IllegalArgumentException("La estructura de soporte no puede estar vacia.");
        }
        this.estructuraSoporte = estructuraSoporte;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Invertebrado";
    }
}
