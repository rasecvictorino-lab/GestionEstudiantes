// Clase derivada que hereda de Estudiante
public class Estudianteposgrado extends Estudiante {

    // Atributo propio de la clase derivada
    private String lineaInvestigacion;

    // Constructor de la clase derivada
    public Estudianteposgrado(String nombre, int edad, String genero,
            String nacionalidad, String correo, String direccion,
            String matricula, String carrera, String universidad,
            String lineaInvestigacion) {

        // Llama al constructor de la clase padre
        super(nombre, edad, genero, nacionalidad, correo,
              direccion, matricula, carrera, universidad);

        // Inicializa el atributo propio
        this.lineaInvestigacion = lineaInvestigacion;
    }

    // Método exclusivo de la clase derivada
    public void publicarArticulo() {
        System.out.println(getNombre() + " ha publicado un artículo de investigación.");
    }

    // Sobrescribe el método de la clase padre
    @Override
    public void mostrarInformacion() {

        // Muestra la información heredada de la clase padre
        super.mostrarInformacion();

        // Muestra la información propia de la clase derivada
        System.out.println("Línea de investigación: " + lineaInvestigacion);
        System.out.println("Tipo de estudiante: Posgrado");
        System.out.println("===================================");
    }
}