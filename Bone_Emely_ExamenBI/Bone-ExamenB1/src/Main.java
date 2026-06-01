import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);
    //Persona p = new Estudiante("Emely","eme@epn.edu.ec",21);
    Curso c = new Curso();



    int opcion;


    do{
        System.out.println("------- SISTEMA ACADEMICO ---------");
        System.out.println("1. Registrar Estudiante");
        System.out.println("2. Buscar Estudiante");
        System.out.println("3. Registrar Nota");
        System.out.println("4. Actualizar Nota");
        System.out.println("5. Eliminar Nota");
        System.out.println("6. Mostrar el Promedio del curso");
        System.out.println("7. Mostrar el mejor estudiante");
        System.out.println("8. Mostrar Estudiantes");
        System.out.println("9.Salir");
        System.out.println("Ingrese una opcion: ");
        opcion= entrada.nextInt();

        switch (opcion){
            case (1):
                System.out.println("============== ");
                String nombre1 = entrada.nextLine();

                System.out.println("Ingrese el nombre: ");
                String nombre = entrada.nextLine();

                System.out.println("Correo: ");
                String correo = entrada.nextLine();

                System.out.println("Ingrese su edad: ");
                int edad = entrada.nextInt();
                break;
            case (2):
                break;

            case (3):
                System.out.println("Ingrese una nota a registrar: ");
                int nota = entrada.nextInt();
                System.out.println("Nota Registrada");
                break;
            case (4):
                System.out.println("Ingrese el correo del estudiante a bsucar: ");
                String correo1 = entrada.nextLine();
                break;
            case (5):
                System.out.println("Ingrese su correo:");
                String correo2= entrada.nextLine();
                System.out.println("Ingrese la nueva nota: ");
                double notaN = entrada.nextInt();
                break;

            case (6):

                break;
            case (7):

                break;
            case (8):

                break;
            case (9):
                System.out.println("Saliendoo");
                return;
        }
    }while (opcion!=10);
        System.out.println("Opcion invalida");
    ;

}

@Override
public String toString() {
    return super.toString();
}
