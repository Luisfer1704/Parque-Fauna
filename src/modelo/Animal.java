package modelo;

public abstract class Animal {
    private int id;
    private String nombre;
    private  int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEdad(energia);
        setHabitat(habitat);
        setCantidadAlimentos(cantidadAlimentos);
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser un número positivo mayor que 0");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0){
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if(peso < 0){
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        if(energia <0 || energia >100){
            throw new IllegalArgumentException("La energia debe estar entre 0 y 100.");
        }
        this.energia = energia;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        if(habitat == null || habitat.trim().isEmpty()){
            throw new IllegalArgumentException("El habitad debe estar asignada.");
        }
        this.habitat = habitat;
    }

    public int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        if(cantidadAlimentos < 0){
            throw new IllegalArgumentException("La cantidad de alimento no debe ser negativa.");
        }
        this.cantidadAlimentos = cantidadAlimentos;
    }
    //METODOS
    public abstract void emitirSonido();
    public abstract String obtenerTipoAnimal();
    public abstract Animal copia();

    public void mostrarInformacion(){
        System.out.println("["+ obtenerTipoAnimal() + getClass().getSimpleName() + "]"
        + "ID: " + id + ", Nombre: " + nombre + ", Edad: " + edad + ", Peso: " + peso
        + ", Energia: " + energia + ", Habitat: " + habitat + ", Alimentaciones: " + cantidadAlimentos
        );
    };
    public void descansar(){
        ajustarEnergia(10);
    };
    public void descansar(int minutos){
        if(minutos <= 0){
            throw new IllegalArgumentException("Los minutos deben ser mayor que cero.");
        }
        ajustarEnergia(minutos);
    };
    public void alimentar(){
        ajustarEnergia(20);
        this.cantidadAlimentos++;
    };
    public void alimentar(int cantidad){
        if(cantidad <= 0){
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }
        ajustarEnergia(cantidad);
        this.cantidadAlimentos++;
    };
    public void ajustarEnergia(int delta){
        int nuevaEnergia = this.energia + delta;
        if(nuevaEnergia < 0){
            nuevaEnergia = 0;
        } else if (nuevaEnergia > 100) {
            nuevaEnergia = 100;
        }
        this.energia = nuevaEnergia;
    };

    public boolean gastarEnergia(int costo){
        if (costo < 0){
            throw new IllegalArgumentException("El costo de energia no puede ser negativo.");
        }
        if (this.energia < costo) {
            return false;
        }
        this.energia -= costo;
        return true;
    }
}
