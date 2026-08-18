public abstract class Vehiculo {

    // Atributo encapsulado
    private String matricula;

    // Constructor
    public Vehiculo(String matricula) {
        this.matricula = matricula;
    }

    // Getter
    public String getMatricula() {
        return matricula;
    }

    // Setter
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    // Método abstracto
    public abstract double calcularTiempoViaje(double distanciaKm);
}