// clase que representa a un estudiante
public class Estudiante {
    // atributos de la clase
    private String nombre;
    private int edad;
    private String genero;
    private String nacionalidad;
    private String correo;
    private String direccion;
    private String matricula;
    private String carrera;
    private String universidad;

    // constructor de la clase
    public Estudiante(String nombre, int edad, String genero, String nacionalidad, String correo, String direccion, String matricula, String carrera, String universidad) {
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
        this.nacionalidad = nacionalidad;
        this.correo = correo;
        this.direccion = direccion;
        this.matricula = matricula;
        this.carrera = carrera;
        this.universidad = universidad;
    }
    // metodos para mostrar informacion del estudiante
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Genero: " + genero);
        System.out.println("Nacionalidad: " + nacionalidad);
        System.out.println("Correo: " + correo);
        System.out.println("Direccion: " + direccion);
        System.out.println("Matricula: " + matricula);
        System.out.println("Carrera: " + carrera);
        System.out.println("Universidad: " + universidad);

        System.out.println("===================================");
    }
    // metodos para cambiar informacion del estudiante
    public void cambiarCarrera(String nuevaCarrera) {
        this.carrera = nuevaCarrera;
    }

    public void cambiarCorreo(String nuevoCorreo) {
        this.correo = nuevoCorreo;
    }

    public void cambiarDireccion(String nuevaDireccion) {
        this.direccion = nuevaDireccion;
    }
    
    // metodo para obtener el nombre del estudiante
    public String getNombre() {
        return nombre;
    }
    
    // metodo para obtener la matricula del estudiante
    public String getMatricula() { 
        return matricula;
    }
    
    // metodo para obtener la carrera del estudiante
    public String getCarrera() {
        return carrera;
    }
    
    // metodo para obtener el correo del estudiante
    public String getCorreo() {
        return correo;
    }
//herencia
//metodo para obtener la edad del estudiante
    public int getEdad() {
        return edad;
    }
    
    // metodo para obtener el genero del estudiante
    public String getGenero() {
        return genero;
    }
    
    // metodo para obtener la nacionalidad del estudiante
    public String getNacionalidad() {
        return nacionalidad;
    }
    
    // metodo para obtener la direccion del estudiante
    public String getDireccion() {
        return direccion;
    }
    
    // metodo para obtener la universidad del estudiante
    public String getUniversidad() {
        return universidad;
    }
}