package org.example;

// Clase que representa la relación entre Estudiante y Libro
public class Prestamo {

    // Asociación con otras clases
    private Estudiante estudiante;
    private Libro libro;

    // Constructor vacio


    public Prestamo() {
    }

    // Constructor con atributos


    public Prestamo(Estudiante estudiante, Libro libro) {
        this.estudiante = estudiante;
        this.libro = libro;
    }

    // Getters y Setters


    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    // Metodo para mostrar información del préstamo
    @Override
    public String toString() {
        return "Prestamo{" +
                "estudiante=" + estudiante.getNombre() +
                ", libro=" + libro.getTitulo() +
                '}';
    }
}
