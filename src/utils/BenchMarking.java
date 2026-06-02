package utils;
import java.util.concurrent.Callable;
import models.Resultado;

public class BenchMarking {
    public static Resultado medirTiempo(
        Callable<Void> funcion,
        String algoritmo,
        String escenario,
        int sample
    ){

        try {
            long inicio = System.nanoTime();
            funcion.call();
            long fin = System.nanoTime();

            double duracion = fin - inicio;
            
            return new Resultado(algoritmo, escenario, sample, duracion / 1_000_000, duracion); // Convertir a milisegundos
        } catch (Exception e) {
            throw new RuntimeException("Error al medir el tiempo de ejecución", e);
        }
    }
}
