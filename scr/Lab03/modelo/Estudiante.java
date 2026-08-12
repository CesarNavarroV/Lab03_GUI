package Lab03.modelo;

public class Estudiante {

    // Atributos privados
    private String carnet;
    private String nombre;
    private String carrera;

    // Constructor
    public Estudiante(String carnet, String nombre, String carrera) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    // Getter del carnet
    public String getCarnet() {
        return carnet;
    }

    // Getter del nombre
    public String getNombre() {
        return nombre;
    }

    // Getter de la carrera
    public String getCarrera() {
        return carrera;
    }

    // Sobrescribe el método toString()
    @Override
    public String toString() {
        return carnet + " - " + nombre + " (" + carrera + ")";
    }
}