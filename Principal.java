// Clase principal donde inicia el programa
import java.util.Scanner;   
public class Principal {
    
    public static void main(String[] args) {
        
        Estudiante estudiante = null;
        
        try (Scanner teclado = new Scanner(System.in)){
    
        int opcion;
    do {
        System.out.println("\n==================================");
        System.out.println(" SISTEMA DE GESTION DE ESTUDIANTES");
        System.out.println("==================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Mostrar informacion");
        System.out.println("3. Cambiar carrera");
        System.out.println("4. Cambiar correo");
        System.out.println("5. Cambiar direccion");
        System.out.println("6. Salir");
    
        System.out.print("Seleccione una opcion: ");
        opcion = teclado.nextInt();
           
        switch (opcion) {
            case 1:
                System.out.println("\n===== REGISTRAR ESTUDIANTE =====");

                teclado.nextLine(); // Limpiar el enter que queda despues de nextInt()
                
                System.out.print("Nombre: ");
                String nombre = teclado.nextLine();

                System.out.print("Edad: ");
                int edad = teclado.nextInt();
                teclado.nextLine(); // Limpiar el enter

                System.out.print("Genero: ");
                String genero = teclado.nextLine();

                System.out.print("Nacionalidad: ");
                String nacionalidad = teclado.nextLine();

                System.out.print("Correo: ");
                String correo = teclado.nextLine();

                System.out.print("Direccion: ");
                String direccion = teclado.nextLine();

                System.out.print("Matricula: ");
                String matricula = teclado.nextLine();

                System.out.print("Carrera: ");
                String carrera = teclado.nextLine();

                System.out.print("Universidad: ");
                String universidad = teclado.nextLine();

                estudiante = new Estudiante(
                nombre, 
                edad, 
                genero, 
                nacionalidad, 
                correo, 
                direccion, 
                matricula, 
                carrera, 
                universidad
            );
            System.out.println("\nEstudiante registrado exitosamente.");
            break;
            
            case 2:
            if (estudiante != null) {

                System.out.println("\n===== INFORMACION DEL ESTUDIANTE =====");
                estudiante.mostrarInformacion();
            } else {

                System.out.println("\nNo hay estudiante registrado. Por favor, registre un estudiante primero.");
            }
            break;
            
            case 3:
            if (estudiante != null) {    
                System.out.print("\nNueva carrera: ");
                teclado.nextLine(); // Limpiar el enter 
                String nuevaCarrera = teclado.nextLine();

                estudiante.cambiarCarrera(nuevaCarrera);

                System.out.println("Carrera actualizada exitosamente.");
            } else {
                System.out.println("\nNo hay estudiante registrado. Por favor, registre un estudiante primero.");
            }
            break;
            
            case 4:
            if (estudiante != null) {

                System.out.print("\nNuevo correo: ");
                teclado.nextLine(); // Limpiar el enter
                String nuevoCorreo = teclado.nextLine();

                estudiante.cambiarCorreo(nuevoCorreo);
                System.out.println("Correo actualizado exitosamente.");
            } else {
                System.out.println("\nNo hay estudiante registrado. Por favor, registre un estudiante primero.");
            }
            break;
            
            case 5:
            if (estudiante != null) {
                System.out.print("\nNueva direccion: ");
                teclado.nextLine(); // Limpiar el enter
                String nuevaDireccion = teclado.nextLine();

                estudiante.cambiarDireccion(nuevaDireccion);
                System.out.println("Direccion actualizada exitosamente.");
            } else {
                System.out.println("\nNo hay estudiante registrado. Por favor, registre un estudiante primero.");
            }
            break;
            
            case 6: 
                System.out.println("Gracias por utilizar el sistema...");
                break;
            default:
                System.out.println("Opcion invalida, intente de nuevo...");
                break;
        }

    
    } while (opcion != 6);
    
        }
    }
}

       

