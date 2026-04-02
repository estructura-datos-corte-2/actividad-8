# actividad-8
Gestor de Tareas con LinkedList
Implementación en Java usando Collections Framework
Descripción del Proyecto

Este proyecto desarrolla una aplicación de gestión de tareas (To-Do List) en consola, utilizando la clase LinkedList del framework de colecciones de Java.

El sistema permite almacenar, organizar y manipular tareas con diferentes niveles de prioridad y fechas, aplicando operaciones de inserción, eliminación y ordenamiento mediante herramientas propias del lenguaje.

Objetivo

Demostrar el uso eficiente del Collections Framework de Java mediante:

Manipulación de colecciones dinámicas (LinkedList)
Implementación de ordenamiento con múltiples criterios
Uso de expresiones lambda para filtrado
Aplicación de programación orientada a objetos
Fundamento Teórico
LinkedList

LinkedList es una implementación de lista doblemente enlazada que permite:

Inserciones y eliminaciones eficientes en cualquier posición
Recorrido en ambas direcciones
Flexibilidad en la manipulación de datos

A diferencia de estructuras basadas en arreglos, no requiere desplazamiento de elementos al insertar o eliminar.

Comparator

La interfaz Comparator permite definir criterios personalizados de ordenamiento.

En este proyecto, se implementa un comparador que evalúa:

Prioridad de la tarea
Fecha de vencimiento

Esto permite ordenar la lista de forma jerárquica.

Funcionamiento del Sistema
Se crean tareas con:
Descripción
Fecha
Nivel de prioridad
Estado de completitud
Las tareas se almacenan en una LinkedList.
El sistema permite:
Agregar tareas
Eliminar tareas completadas
Ordenar tareas por prioridad y fecha
Mostrar tareas en consola
Estructura del Proyecto
Tarea.java

Representa una tarea del sistema.

Atributos:

descripcion
fecha (LocalDate)
prioridad (enum)
completada (boolean)

Incluye un método toString() para la visualización formateada.

Prioridad.java

Enumeración que define los niveles de prioridad:

ALTA
MEDIA
BAJA

El orden natural del enum influye en la comparación.

GestorTareas.java

Clase encargada de la lógica principal.

Funciones:

agregar(Tarea t) → añade tareas a la lista
eliminarCompletadas() → elimina tareas usando removeIf
ordenar() → organiza la lista usando Collections.sort
mostrar() → imprime las tareas
TareaComparator.java

Implementa la interfaz Comparator<Tarea>.

Lógica:

Compara prioridades
Si son iguales, compara fechas

Esto asegura un orden consistente y estructurado.

MainTareas.java

Clase de ejecución del programa.

Permite:

Crear el gestor
Insertar tareas
Ordenarlas
Visualizarlas
Algoritmos Clave
Eliminación con Lambda
lista.removeIf(t -> t.completada);

Permite eliminar elementos de forma eficiente sin recorrer manualmente la lista.

Ordenamiento Compuesto
Collections.sort(lista, new TareaComparator());

El comparador aplica múltiples criterios de orden:

Primero prioridad
Luego fecha
Ejemplo de Ejecución

Salida en consola:

Estudiar | ALTA | 2026-04-02 | ✘
Dormir | BAJA | 2026-04-03 | ✘

Ejecución del Proyecto

Compilación:
javac *.java

Ejecución:
java MainTareas

Análisis: LinkedList vs ArrayList
LinkedList

Ventajas:

Inserciones rápidas (O(1) en extremos)
Eliminaciones eficientes
No requiere desplazamiento de elementos

Desventajas:

Acceso por índice más lento (O(n))
ArrayList

Ventajas:

Acceso rápido por índice (O(1))
Mejor rendimiento en lectura secuencial

Desventajas:

Inserciones costosas en posiciones intermedias (O(n))
Requiere desplazamiento de elementos
Justificación de la Estructura

Se selecciona LinkedList debido a que el sistema requiere:

Inserciones frecuentes
Eliminaciones dinámicas
Reorganización constante de elementos

Estas operaciones son más eficientes en listas enlazadas que en estructuras basadas en arreglos.

Consideraciones Técnicas
El orden depende del comparador implementado
El enum Prioridad define jerarquía de orden
El sistema es escalable para incluir persistencia en archivos (CSV)
Conclusión

El uso de LinkedList junto con Comparator permite desarrollar un sistema flexible y eficiente para la gestión de tareas. Este proyecto demuestra el aprovechamiento del Collections Framework y la aplicación de estructuras de datos en un problema real.

Autor

Estudiante: juan camilo puentes lara
Asignatura: Estructuras de Datos