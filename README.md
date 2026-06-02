## Tabla 1. Escenario 1: arreglo completamente desordenado

| Tamaño de muestra | Tiempo Inserción | Tiempo QuickSort | Algoritmo más rápido | Observación |
|---|---|---|---|---|
| 10.000 | 2180,80 ms | 14,84 ms | ``QuickSort`` | QuickSort es (x147) veces más rápido que el método de InsertSort. |
| 50.000 |  76532,26 ms | 128,40 ms | ``QuickSort`` | En este caso, el arreglo aumenta 5 veces más, QuickSort sigue estable y al menos (x596) más rápido que el InsertSort. |
| 100.000 | 292617,63 ms | 380,86 ms | ``QuickSort`` | El arreglo aumenta nuevamente y está vez, el doble. QuickSort sigue siendo (x768) más rápido que InsertSort.|

## Tabla 2. Escenario 2: arreglo ordenado más una nueva persona

| Tamaño de muestra | Tiempo Inserción | Tiempo QuickSort | Algoritmo más rápido | Observación |
|---|---|---|---|---|
| 10.001 | 2,29 ms | 16,62 ms | ``InsertSort`` | Esta vez, InsertSort toma la delantera y es (x8) veces más rápido que QuickSort a diferencia del escenario anterior. |
| 50.001 | 4,66 ms | 134,26 ms | ``InsertSort`` | QuickSort se tarda demasiado a comparación de su tiempo anterior. InsertSort es (x28.8) veces más rápido. |
| 100.001 | 15,02 ms | 412,20 ms | ``InsertSort`` | InsertSort escala bien, mientras que Quick sort se tarda más del doble que en el arreglo anterior. |

## Análisis requerido

Después de completar las tablas, se debe responder:

- ¿Qué algoritmo fue más rápido en el escenario desordenado?
El método más rapido fue el QuickSort, a diferencia del InsertSort
- ¿Qué algoritmo fue más rápido en el escenario casi ordenado? El método InsertSort fue el más rapido en el segundo escenario.

- ¿El crecimiento del tamaño de muestra afectó por igual a los dos algoritmos? Si, a medida que los arreglos crecían, el tiempo para ordenar aumenta, y entre ambos métodos, se nota mucho más la diferencia. 

- ¿Por qué Inserción puede mejorar cuando el arreglo ya está casi ordenado? Sabiendo que este método toma cada elemento y compara hacia atrás, hasta encontrar su lugar correcto. Debido a que los datos se encuentran casi ordenados, en el escenario anterior ``100.000`` y ahora, ``100.001``, el número de comparaciones se reduce, por lo tanto tarda menos.

- ¿Por qué QuickSort suele ser mejor cuando los datos están muy desordenados?
El método ``QuickSort`` elige un valor central, mejor conocido como ``pivote``, y divide el arreglo en dos mitades iguales, así sucesivamente, hasta obtener partes más pequeñas y fáciles de manejar. Entonces, al ``QuickSort`` tener un arreglo de 100.000 datos, se puede permitir ordenarlos de manera más equilibrada y se puede ver en los ``380,86 ms`` que tardó ``QuickSort`` frente al tiempo de InsertSort de ``292617,63 ms``


*Nota:* Los resultados, observaciones y análisis deben ser escritos por cada uno con base en su ejecución. No se permite presentar análisis generados por IA.

## Conclusiones

Se debe redactar al menos tres conclusiones propias. Las conclusiones deben estar relacionadas directamente con los tiempos obtenidos.

- Conclusión 1: Para arreglos desordenados, es mejor utilizar el método de ordenamiento avanzado ``QuickSort`` gracias a su complejidad O(log n)
- Conclusión 2: Para arreglos casi ordenados, es mejor utilizar el método de ordenamiento avanzado ``InsertSort`` por su complejidad O(n)
- Conclusión 3: En el primer escenario, fue donde se pudo notar que ambos métodos tuvieron un notable desbordamiento en tiempo, donde InsertSort paso de ``2180,80 ms`` -> ``292617,63 ms`` y, QuickSort de ``14,84 ms`` -> ``380,86 ms``

*Importante:* Las conclusiones no pueden ser generadas con IA. Deben reflejar su análisis a partir de los resultados reales de la práctica.