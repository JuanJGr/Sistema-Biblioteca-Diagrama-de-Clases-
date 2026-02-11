package org.example;

// Clase que hereda de Persona
public class Estudiante extends Persona {

    // Atributo propio del estudiante
    private String carrera;

    // Constructor que usa super para heredar atributos
    public Estudiante(String nombre, int edad, String carrera) {
        super(nombre, edad);
        this.carrera = carrera;
    }

    // Getter y Setter
    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    // Sobrescritura del metodo toString
    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + getNombre() + '\'' +
                ", edad=" + getEdad() +
                ", carrera='" + carrera + '\'' +
                '}';
    }
}
