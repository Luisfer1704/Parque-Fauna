package app;

import contratos.*;
import modelo.*;
import servicios.ParqueFauna;

import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ParqueFauna parque = new ParqueFauna();

    public static void main(String[] args) {
        int opcion;

        do {
            imprimirMenu();
            opcion = leerEntero("Seleccione una opción: ");
            try{
                switch (opcion){
                    case 1 -> registrarAnimalMenu();
                    case 2 -> mostrarTodosMenu();
                    case 3 -> buscarPorIdMenu();
                    case 4 -> buscarPorNombreMenu();
                    case 5 -> modificarAnimalMenu();
                    case 6 -> eliminarAnimalMenu();
                    case 7 -> escucharSonidosMenu();
                    case 8 -> clasificarPorTipoMenu();
                    case 9 -> clasificarPorCapacidadMenu();
                    case 10 -> ejecutarActividadMenu();
                    case 11 -> alimentarMenu();
                    case 12 -> descansarMenu();
                    case 13 -> duplicarMenu();
                    case 14 -> mostrarVariasCapacidadesMenu();
                    case 15 -> mostrarEstadisticasMenu();
                    case 0 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opcion invalida. Intente nuevamente.");
                }

            }catch (IllegalArgumentException e){
                System.out.println("Error de validacion: " + e.getMessage());
            }
        }while (opcion != 0);
    }
    private static int leerEntero(String msg){
        while (true){
            System.out.println(msg);
            try{
                return Integer.parseInt(sc.nextLine().trim());
            }catch (Exception e){
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private static double leerDouble(String msg){
        while (true) {
            System.out.println(msg);
            try{
                return Double.parseDouble(sc.nextLine().trim());
            }catch (Exception e){
                System.out.println("Ingrese un numero decimal válido.");
                }
        }
    }
    private static  String leerTexto(String msg){
        System.out.println(msg);
        return sc.nextLine();
    }
    private static void imprimirMenu() {
        System.out.println("\n--- PARQUE DE FAUNA ---");
        System.out.println("1. Registrar animal");
        System.out.println("2. Mostrar todos los animales");
        System.out.println("3. Buscar animal por ID");
        System.out.println("4. Buscar animal por nombre");
        System.out.println("5. Modificar informacion de un animal");
        System.out.println("6. Eliminar animal");
        System.out.println("7. Escuchar sonidos");
        System.out.println("8. Clasificar animales por tipo");
        System.out.println("9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadisticas");
        System.out.println("0. Salir");
    }
    private static void registrarAnimalMenu() {
        System.out.println("Especies disponibles: 1) Aguila  2) Delfin  3) Pulpo 4) Delfin 5) Cisne 6) Cocodrrilo 7) Cuy 8) Elefante " +
                "9) Flamenco 10) Foca 11) Ganso 12) Gato 13) Guepardo 14) Hipopotamo 15) Jaguar 16) Koala 17) Loro 18) Mono 19) Murcielago " +
                "20) Nutria 21) Orca 22) Pato 23) Pelicano 24) Perro 25) Pinguino 26) Tiburon 27) TortugaTerrestre");
        int tipo = leerEntero("Tipo: ");
        int id = leerEntero("ID: ");
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad: ");
        double peso = leerDouble("Peso: ");
        int energia = leerEntero("Energia (0-100): ");
        String habitat = leerTexto("Habitat: ");
        int alimentos = leerEntero("Cantidad de alimentos inicial: ");

        Animal nuevo = switch (tipo) {
            case 1 -> new Aguila(id, nombre, edad, peso, energia, habitat, alimentos, leerDouble("Envergadura alas: "));
            case 2 -> new Delfin(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 3 -> new Pulpo(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Estructura soporte: "));
            case 4 -> new Avestruz(id, nombre, edad, peso, energia, habitat, alimentos, leerDouble("Envergadura alas: "));
            case 5 -> new Cisne(id, nombre, edad, peso, energia, habitat, alimentos, leerDouble("Envergadura alas: "));
            case 6 -> new Cocodrilo(id, nombre, edad, peso, energia, habitat, alimentos, leerEntero("Temperatura corporal:"));
            case 7 -> new Cuy(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 8 -> new Elefante(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 9 -> new Flamenco(id, nombre, edad, peso, energia, habitat, alimentos, leerDouble("Envergadura alas: "));
            case 10 -> new Foca(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 11 -> new Ganso(id, nombre, edad, peso, energia, habitat, alimentos, leerDouble("Envergadura alas: "));
            case 12 -> new Gato(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 13 -> new Guepardo(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 14 -> new Hipopotamo(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 15 -> new Jaguar(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 16 -> new Koala(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 17 -> new Loro(id, nombre, edad, peso, energia, habitat, alimentos, leerDouble("Envergadura alas: "));
            case 18 -> new Mono(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 19 -> new Murcielago(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 20 -> new Nutria(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 21 -> new Orca(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 22 -> new Pato(id, nombre, edad, peso, energia, habitat, alimentos, leerDouble("Envergadura alas: "));
            case 23 -> new Pelicano(id, nombre, edad, peso, energia, habitat, alimentos, leerDouble("Envergadura alas: "));
            case 24 -> new Perro(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo pelaje: "));
            case 25 -> new Pinguino(id, nombre, edad, peso, energia, habitat, alimentos, leerDouble("Envergadura alas: "));
            case 26 -> new Tiburon(id, nombre, edad, peso, energia, habitat, alimentos, leerTexto("Tipo de agua: "));
            case 27 -> new TortugaTerrestre(id, nombre, edad, peso, energia, habitat, alimentos, leerEntero("Temperatura corporal: "));
            default -> throw new IllegalArgumentException("Tipo de animal no valido.");
        };
        parque.registrarAnimal(nuevo);
        System.out.println("Animal registrado con exito.");
    }
    private static void mostrarTodosMenu() {
        List<Animal> lista = parque.getAnimales();
        if (lista.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : lista) {
            a.mostrarInformacion();
        }
    }

    private static void buscarPorIdMenu() {
        int id = leerEntero("Ingrese ID: ");
        Animal a = parque.getAnimalesPorId().get(id);
        if (a == null) {
            System.out.println("No se encontro animal con ID " + id);
        } else {
            a.mostrarInformacion();
        }
    }

    private static void buscarPorNombreMenu() {
        String buscado = leerTexto("Ingrese nombre o parte del nombre: ").trim().toLowerCase();
        boolean encontrado = false;
        for (Animal a : parque.getAnimales()) {
            if (a.getNombre().toLowerCase().contains(buscado)) {
                a.mostrarInformacion();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron coincidencias.");
        }
    }

    private static void modificarAnimalMenu() {
        int id = leerEntero("ID del animal a modificar: ");
        Animal a = parque.getAnimalesPorId().get(id);
        if (a == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        a.setNombre(leerTexto("Nuevo nombre: "));
        a.setEdad(leerEntero("Nueva edad: "));
        a.setPeso(leerDouble("Nuevo peso: "));
        a.setHabitat(leerTexto("Nuevo habitat: "));
        System.out.println("Informacion actualizada.");
    }

    private static void eliminarAnimalMenu() {
        int id = leerEntero("ID a eliminar: ");
        if (parque.eliminarAnimal(id)) {
            System.out.println("Animal eliminado.");
        } else {
            System.out.println("No existia un animal con ese ID.");
        }
    }

    private static void escucharSonidosMenu() {
        List<Animal> lista = parque.getAnimales();
        if (lista.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : lista) {
            a.emitirSonido();
        }
    }

    private static void clasificarPorTipoMenu() {
        String tipo = leerTexto("Tipo (Mamifero, Ave, Reptil, Pez, Invertebrado): ").trim();
        boolean encontrado = false;
        for (Animal a : parque.getAnimales()) {
            if (a.obtenerTipoAnimal().equalsIgnoreCase(tipo)) {
                a.mostrarInformacion();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay animales registrados de ese tipo.");
        }
    }

    private static void clasificarPorCapacidadMenu() {
        System.out.println("1. Voladores  2. Nadadores  3. Caminantes  4. Trepadores  5. Corredores  6. Buceadores  0. Regresar");
        int cap = leerEntero("Opcion: ");
        switch (cap) {
            case 1 -> {
                for (Volador v : parque.getVoladores()) ((Animal) v).mostrarInformacion();
            }
            case 2 -> {
                for (Nadador n : parque.getNadadores()) ((Animal) n).mostrarInformacion();
            }
            case 3 -> {
                for (Caminante c : parque.getCaminantes()) ((Animal) c).mostrarInformacion();
            }
            case 4 -> {
                for (Trepador t : parque.getTrepadores()) ((Animal) t).mostrarInformacion();
            }
            case 5 -> {
                for (Corredor r : parque.getCorredores()) ((Animal) r).mostrarInformacion();
            }
            case 6 -> {
                for (Buceador b : parque.getBuceadores()) ((Animal) b).mostrarInformacion();
            }
            case 0 -> {}
            default -> System.out.println("Opcion invalida.");
        }
    }

    private static void ejecutarActividadMenu() {
        System.out.println("1. Volar  2. Nadar  3. Caminar  4. Trepar  5. Correr  6. Bucear  0. Regresar");
        int act = leerEntero("Actividad: ");
        if (act == 0) return;
        if (act < 1 || act > 6) {
            System.out.println("Actividad invalida.");
            return;
        }

        int id = leerEntero("ID del animal: ");
        Animal animal = parque.getAnimalesPorId().get(id);
        if (animal == null) {
            System.out.println("No existe un animal con el ID " + id);
            return;
        }

        switch (act) {
            case 1 -> {
                if (!(animal instanceof Volador)) {
                    System.out.println("Capacidad no soportada: " + animal.getNombre() + " no puede volar.");
                } else if (animal.getEnergia() < 15) {
                    System.out.println("Energia insuficiente para volar (requiere 15, tiene " + animal.getEnergia() + ").");
                } else {
                    ((Volador) animal).volar();
                }
            }
            case 2 -> {
                if (!(animal instanceof Nadador)) {
                    System.out.println("Capacidad no soportada: " + animal.getNombre() + " no puede nadar.");
                } else if (animal.getEnergia() < 10) {
                    System.out.println("Energia insuficiente para nadar (requiere 10, tiene " + animal.getEnergia() + ").");
                } else {
                    ((Nadador) animal).nadar();
                }
            }
            case 3 -> {
                if (!(animal instanceof Caminante)) {
                    System.out.println("Capacidad no soportada: " + animal.getNombre() + " no puede caminar.");
                } else if (animal.getEnergia() < 5) {
                    System.out.println("Energia insuficiente para caminar (requiere 5, tiene " + animal.getEnergia() + ").");
                } else {
                    ((Caminante) animal).caminar();
                }
            }
            case 4 -> {
                if (!(animal instanceof Trepador)) {
                    System.out.println("Capacidad no soportada: " + animal.getNombre() + " no puede trepar.");
                } else if (animal.getEnergia() < 12) {
                    System.out.println("Energia insuficiente para trepar (requiere 12, tiene " + animal.getEnergia() + ").");
                } else {
                    ((Trepador) animal).trepar();
                }
            }
            case 5 -> {
                if (!(animal instanceof Corredor)) {
                    System.out.println("Capacidad no soportada: " + animal.getNombre() + " no puede correr.");
                } else if (animal.getEnergia() < 20) {
                    System.out.println("Energia insuficiente para correr (requiere 20, tiene " + animal.getEnergia() + ").");
                } else {
                    ((Corredor) animal).correr();
                }
            }
            case 6 -> {
                if (!(animal instanceof Buceador)) {
                    System.out.println("Capacidad no soportada: " + animal.getNombre() + " no puede bucear.");
                } else if (animal.getEnergia() < 18) {
                    System.out.println("Energia insuficiente para bucear (requiere 18, tiene " + animal.getEnergia() + ").");
                } else {
                    ((Buceador) animal).bucear();
                }
            }
        }
    }

    private static void alimentarMenu() {
        int id = leerEntero("ID del animal: ");
        Animal a = parque.getAnimalesPorId().get(id);
        if (a == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        int modo = leerEntero("1. Alimentar estandar (+20)  2. Alimentar por cantidad (+5 c/u): ");
        if (modo == 1) {
            a.alimentar();
        } else if (modo == 2) {
            a.alimentar(leerEntero("Cantidad: "));
        } else {
            System.out.println("Modo invalido.");
            return;
        }
        System.out.println("Energia actual: " + a.getEnergia() + " | Alimentaciones: " + a.getCantidadAlimentos());
    }

    private static void descansarMenu() {
        int id = leerEntero("ID del animal: ");
        Animal a = parque.getAnimalesPorId().get(id);
        if (a == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        int modo = leerEntero("1. Descansar estandar (+10)  2. Descansar por minutos (+1/min): ");
        if (modo == 1) {
            a.descansar();
        } else if (modo == 2) {
            a.descansar(leerEntero("Minutos: "));
        } else {
            System.out.println("Modo invalido.");
            return;
        }
        System.out.println("Energia actual: " + a.getEnergia());
    }

    private static void duplicarMenu() {
        int idOrig = leerEntero("ID del animal a duplicar: ");
        int nuevoId = leerEntero("Nuevo ID para la copia: ");
        Animal copia = parque.duplicarAnimal(idOrig, nuevoId);
        System.out.println("Duplicado con exito. Nuevo ID: " + copia.getId());
    }

    private static void mostrarVariasCapacidadesMenu() {
        boolean alguno = false;
        for (Animal a : parque.getAnimales()) {
            int caps = contarCapacidades(a);
            if (caps >= 2) {
                System.out.println(a.getNombre() + " (ID: " + a.getId() + ") -> " + caps + " capacidades");
                alguno = true;
            }
        }
        if (!alguno) {
            System.out.println("No hay animales con varias capacidades.");
        }
    }

    private static void mostrarEstadisticasMenu() {
        ArrayList<Animal> animales = parque.getAnimales();
        System.out.println("\n=== ESTADISTICAS DEL PARQUE ===");
        System.out.println("Total de animales: " + animales.size());
        System.out.println("Por capacidad -> Voladores: " + parque.getVoladores().size()
                + " | Nadadores: " + parque.getNadadores().size()
                + " | Caminantes: " + parque.getCaminantes().size()
                + " | Trepadores: " + parque.getTrepadores().size()
                + " | Corredores: " + parque.getCorredores().size()
                + " | Buceadores: " + parque.getBuceadores().size());

        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados para calcular promedios o extremos.");
            return;
        }

        Map<String, Integer> porTipo = new LinkedHashMap<>();
        int unaCap = 0, dosCap = 0, tresOMasCap = 0;
        int sumaEdad = 0, sumaEnergia = 0, totalAlimentaciones = 0, bajaEnergia = 0;
        double sumaPeso = 0;
        Animal mayorPeso = animales.get(0);
        Animal mayorEdad = animales.get(0);

        for (Animal a : animales) {
            porTipo.put(a.obtenerTipoAnimal(), porTipo.getOrDefault(a.obtenerTipoAnimal(), 0) + 1);

            int caps = contarCapacidades(a);
            if (caps == 1) unaCap++;
            else if (caps == 2) dosCap++;
            else if (caps >= 3) tresOMasCap++;

            sumaEdad += a.getEdad();
            sumaPeso += a.getPeso();
            sumaEnergia += a.getEnergia();
            totalAlimentaciones += a.getCantidadAlimentos();
            if (a.getEnergia() < 20) bajaEnergia++;

            if (a.getPeso() > mayorPeso.getPeso()) mayorPeso = a;
            if (a.getEdad() > mayorEdad.getEdad()) mayorEdad = a;
        }

        System.out.println("Por tipo: " + porTipo);
        System.out.println("Animales con 1 capacidad: " + unaCap
                + " | 2 capacidades: " + dosCap
                + " | 3 o mas capacidades: " + tresOMasCap);
        System.out.printf("Promedios -> Edad: %.2f | Peso: %.2f | Energia: %.2f%n",
                (double) sumaEdad / animales.size(),
                sumaPeso / animales.size(),
                (double) sumaEnergia / animales.size());
        System.out.println("Mayor peso: " + mayorPeso.getNombre() + " (" + mayorPeso.getPeso() + ")");
        System.out.println("Mayor edad: " + mayorEdad.getNombre() + " (" + mayorEdad.getEdad() + ")");
        System.out.println("Energia inferior a 20: " + bajaEnergia);
        System.out.println("Total de alimentaciones: " + totalAlimentaciones);
    }

    private static int contarCapacidades(Animal a) {
        int count = 0;
        if (a instanceof Volador) count++;
        if (a instanceof Nadador) count++;
        if (a instanceof Caminante) count++;
        if (a instanceof Trepador) count++;
        if (a instanceof Corredor) count++;
        if (a instanceof Buceador) count++;
        return count;
    }

}
