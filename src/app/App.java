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
        imprimirResultados(r2);

    }

    public static void ejecutarEscenarioOrdenado(int size, SortPersonaMethods metodos){
        Persona[] base = generarPersonas(size); //genera uba base y ordena
        metodos.insertSort(base); //ordena el arreglo base

        Persona[] casiOrdenado = new Persona[size +1]; // crea un arreglo con +1 posicion
        for(int i =0; i< size; i++){ //copia personas ordenadas
            casiOrdenado[i] = base[i];
        }

        casiOrdenado[size] = new Persona("Persona" + (size + 1), (int)(Math.random() * 101));
        Persona[] copiaInsertSort = casiOrdenado.clone(); // crea copias independientes
        Persona[] copiaQuickSort = casiOrdenado.clone();

        Callable<Void> insert = () -> {
            metodos.insertSort(copiaInsertSort);
            return null;
        };

        Callable<Void> quick = () -> {
            metodos.quickSort(copiaQuickSort, 0, copiaQuickSort.length - 1);
            return null;
        };

        Resultado r1 = BenchMarking.medirTiempo(insert, "Insert Sort", "Casi ordenado + 1 persona", size + 1);
        Resultado r2 = BenchMarking.medirTiempo(quick,  "Quick Sort",  "Casi ordenado + 1 persona", size + 1);

        imprimirResultados(r1);
        imprimirResultados(r2);
    }

    public static void imprimirResultados(Resultado r1){
        System.out.printf("%s | %s | %d | %.2f ms%n",
        r1.getEscenario(),
        r1.getAlgoritmo(),
        r1.getSample(),
        r1.getTiempoMillis());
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
