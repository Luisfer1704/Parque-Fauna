package servicios;

import contratos.*;
import modelo.Animal;

import java.util.ArrayList;
import java.util.HashMap;

public class ParqueFauna {
    private HashMap<Integer, Animal> animalesPorId = new HashMap<>();
    private ArrayList<Animal> animales = new ArrayList<>();
    private ArrayList<Volador> voladores = new ArrayList<>();
    private ArrayList<Nadador> nadadores = new ArrayList<>();
    private ArrayList<Caminante> caminantes = new ArrayList<>();
    private ArrayList<Trepador> trepadores = new ArrayList<>();
    private ArrayList<Corredor> corredores = new ArrayList<>();
    private ArrayList<Buceador> buceadores = new ArrayList<>();

    private void clasificarAnimal( Animal animal) {
        if (animal instanceof Volador) {
            Volador v = (Volador) animal;
            voladores.add(v);
        }
        if (animal instanceof Nadador) {
            Nadador n = (Nadador) animal;
            nadadores.add(n);
        }
        if (animal instanceof Caminante) {
            Caminante c = (Caminante) animal;
            caminantes.add(c);
        }
        if (animal instanceof Trepador) {
            Trepador t = (Trepador) animal;
            trepadores.add(t);
        }
        if (animal instanceof Corredor) {
            Corredor r = (Corredor) animal;
            corredores.add(r);
        }
        if (animal instanceof Buceador) {
            Buceador b = (Buceador) animal;
            buceadores.add(b);
        }
    }

    private void desclasificarAnimal(Animal animal){
        if(animal instanceof Volador){
            voladores.remove((Volador) animal);
        }
        if (animal instanceof Nadador) {
            nadadores.remove((Nadador) animal);
        }
        if (animal instanceof Caminante) {
            caminantes.remove((Caminante) animal);
        }
        if (animal instanceof Trepador) {
            trepadores.remove((Trepador) animal);
        }
        if (animal instanceof Corredor) {
            corredores.remove((Corredor) animal);
        }
        if (animal instanceof Buceador) {
            buceadores.remove((Buceador) animal);
        }
    }
    public void registrarAnimal(Animal animal){
        if(animal == null){
            throw new IllegalArgumentException("El animal no puede ser nulo.");
        }
        if(animalesPorId.containsKey(animal.getId())){
            throw new IllegalArgumentException("Ya existe un animal con el ID: "+ animal.getId());
        }
        animalesPorId.put(animal.getId(), animal);
        animales.add(animal);
        clasificarAnimal(animal);
    }

    public Animal duplicarAnimal(int idOriginal, int nuevoId){
        Animal original = animalesPorId.get(idOriginal);
        if(original == null){
            throw new IllegalArgumentException("No existe un animal con el ID " + idOriginal);
        }
        if(animalesPorId.containsKey(nuevoId)){
            throw new IllegalArgumentException("El ID " + nuevoId+ " ya esta registrado en el parque.");
        }
        Animal copia = original.copia();
        copia.setId(nuevoId);
        registrarAnimal(copia);
        return copia;
    }
    public boolean eliminarAnimal(int id) {
        Animal eliminado = animalesPorId.remove(id);
        if (eliminado == null) {
            return false;
        }
        animales.remove(eliminado);
        desclasificarAnimal(eliminado);
        return true;
    }

    public HashMap<Integer, Animal> getAnimalesPorId() {
        return animalesPorId;
    }

    public ArrayList<Animal> getAnimales() {
        return animales;
    }

    public ArrayList<Volador> getVoladores() {
        return voladores;
    }

    public ArrayList<Nadador> getNadadores() {
        return nadadores;
    }

    public ArrayList<Caminante> getCaminantes() {
        return caminantes;
    }

    public ArrayList<Trepador> getTrepadores() {
        return trepadores;
    }

    public ArrayList<Corredor> getCorredores() {
        return corredores;
    }

    public ArrayList<Buceador> getBuceadores() {
        return buceadores;
    }


}
