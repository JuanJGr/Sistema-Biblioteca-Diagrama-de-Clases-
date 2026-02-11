package org.example;

// Clase principal donde se ejecuta el programa
public class Main {

    public static void main(String[] args) {

        // Se crea un objeto Estudiante
        Estudiante e1 = new Estudiante("Carlos", 20, "Ingeniería");

        // Se crea un objeto Libro
        Libro l1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez");

        // Se crea un préstamo asociando estudiante y libro
        Prestamo p1 = new Prestamo(e1, l1);

        // Se muestran los datos
        System.out.println(e1);
        System.out.println(l1);
        System.out.println(p1);
    }
}
