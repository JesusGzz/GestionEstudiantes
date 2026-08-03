//Clase estudiante.
public class Estudiante {

    // Atributos
    private String nombre;
    private String matricula;
    private int edad;
    private double calificacion1;
    private double calificacion2;

    /**
     * Constructor de la clase Estudiante.
     */
    public Estudiante(String nombre, String matricula, int edad, double calificacion1, double calificacion2) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.edad = edad;
        this.calificacion1 = calificacion1;
        this.calificacion2 = calificacion2;
    }

    /**
     * Calcula el promedio de las calificaciones.
     */
    public double calcularPromedio() {
        return (calificacion1 + calificacion2) / 2;
    }

    /**
     * Checa si el estudiante aprobó.
     */
    public boolean aprobo() {
        return calcularPromedio() >= 70;
    }

    /**
     * Muestra la información del estudiante.
     */
    public void mostrarInformacion() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Edad: " + edad);
        System.out.println("Calificación 1: " + calificacion1);
        System.out.println("Calificación 2: " + calificacion2);
        System.out.println("Promedio: " + calcularPromedio());

        if (aprobo()) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }
    }

    public String getNombre() {
            return nombre;
        }

        public String getMatricula() {
            return matricula;
        }

        public int getEdad() {
            return edad;
        }

        public double getCalificacion1() {
            return calificacion1;
        }

        public double getCalificacion2() {
            return calificacion2;
        }
}