package controllers;
import models.Persona;

public class SortPersonaMethods {
    public void insertSort(Persona[] personas){
        int n = personas.length;
            for (int i = 1; i < n; i++) {
                Persona key = personas[i];
                int j = i - 1;
                while (j >= 0 && personas[j].getCriterioOrdenamiento() > key.getCriterioOrdenamiento()) {
                    personas[j + 1] = personas[j];
                    j = j - 1;
                }
                personas[j + 1] = key; 
            }
    }

    public void quickSort(Persona[] personas, int inicio, int fin) {
        if (inicio < fin) {
            // Pivot aleatorio para evitar StackOverflow
            int pivotIdx = inicio + (int)(Math.random() * (fin - inicio));
            Persona temp = personas[pivotIdx];
            personas[pivotIdx] = personas[fin];
            personas[fin] = temp;

            int indicePivote = particionar(personas, inicio, fin);
            quickSort(personas, inicio, indicePivote - 1);
            quickSort(personas, indicePivote + 1, fin);
        }
    }

    public int particionar(Persona[] personas, int inicio, int fin){
        Persona pivote = personas[fin];
        int i = inicio - 1;
       
        for(int j = inicio; j < fin; j++){
            if(personas[j].getCriterioOrdenamiento() <= pivote.getCriterioOrdenamiento()){
                i++;
                intercambiar(personas, i, j);
            }
        }
        intercambiar(personas, i + 1, fin);
        return i + 1;

    }   
    public void intercambiar(Persona[] personas, int i, int j){
        Persona aux = personas[i];
        personas[i] = personas[j];
        personas[j] = aux;
    }                    

      
}
