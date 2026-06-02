package app;

import controllers.SortPersonaMethods;
import models.Persona;
import models.Resultado;
import utils.BenchMarking;
import java.util.concurrent.Callable;

public class App {
    public static void main(String[] args) {
        int [] samples= {10000, 50000, 100000};
        SortPersonaMethods metodos = new SortPersonaMethods();

        for (int size : samples){
            ejecutarEscenarioDesordenado(size, metodos);
            ejecutarEscenarioOrdenado(size, metodos);
        }
    }

    public static void ejecutarEscenarioDesordenado(int size, SortPersonaMethods metodos){
        Persona[] base = generarPersonas(size);
        Persona[] copiaInsertSort = base.clone();
        Persona[] copiaQuickSort = base.clone();

        Callable<Void> insert = () -> {
            metodos.insertSort(copiaInsertSort);
            return null;
        };

        Callable<Void> quick = () -> {
            metodos.quickSort(copiaQuickSort, 0, copiaQuickSort.length - 1);
            return null;
        };

        Resultado r1 = BenchMarking.medirTiempo(insert, "Insert Sort", "Desordenado", size);
        Resultado r2 = BenchMarking.medirTiempo(quick, "Quick Sort", "Desordenado", size);
        
        imprimirResultados(r1);
        imprimirResultados2(r2);

    }
    public static void imprimirResultados(Resultado r1){
        System.out.println(r1.getEscenario() + " | " + r1.getAlgoritmo() + " | " 
        + r1.getSample() + " | " + r1.getTiempoMillis() + " m/s | " + r1.getTiempoNano());
    }

    public static void imprimirResultados2(Resultado r2){
        System.out.println(r2.getEscenario() + " | " + r2.getAlgoritmo() + " | " 
        + r2.getSample() + " | " + r2.getTiempoMillis() + " m/s | " + r2.getTiempoNano());
    }


    public static void ejecutarEscenarioOrdenado(int size, SortPersonaMethods metodos){
    }

    public static Persona[] generarPersonas(int cantidad) {
        Persona[] personas = new Persona[cantidad];
       
        for (int i = 0; i < cantidad; i++) {
            String name = "Persona" + (i + 1);
            int age = (int) (Math.random() * 101); // sale una edad aleatoria entre 0 y 100
            personas[i] = new Persona(name, age);
        }
        return personas;
    }
}
