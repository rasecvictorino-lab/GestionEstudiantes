// Clase derivada que hereda de Estudiante
public class Estudiantelicenciatura extends Estudiante {

    // Atributo propio de la clase derivada
    private int semestre;

    // Constructor de la clase derivada
    public Estudiantelicenciatura(String nombre, int edad, String genero,
            String nacionalidad, String correo, String direccion,
            String matricula, String carrera, String universidad,
            int semestre) {

        // Llama al constructor de la clase padre
        super(nombre, edad, genero, nacionalidad, correo,
                direccion, matricula, carrera, universidad);

        // Inicializa el atributo propio
        this.semestre = semestre;
    }

    // Método exclusivo de la clase derivada
    public void realizarServicioSocial() {
        System.out.println("El estudiante " + getNombre()
                + " con matrícula " + getMatricula()
                + " está realizando su servicio social en el semestre "
                + semestre + ".");
    }

    // Sobrescribe el método de la clase padre
    @Override
    public void mostrarInformacion() {

        // Muestra la información heredada
        super.mostrarInformacion();

        // Muestra la información propia de la clase derivada
        System.out.println("Semestre: " + semestre);
        System.out.println("Tipo de estudiante: Licenciatura");
        System.out.println("===================================");
    }
}