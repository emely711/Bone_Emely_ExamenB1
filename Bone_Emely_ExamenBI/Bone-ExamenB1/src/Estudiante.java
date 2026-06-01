import java.sql.SQLOutput;

public class Estudiante extends Persona {
    private int edad;

    public Estudiante(String nombre, String correo, int edad) {
        super(nombre, correo);
        setEdad(edad);
    }

    @Override
    public String getNombre() {return super.getNombre();}

    @Override
    public String getCorreo() {return super.getCorreo();}

    @Override
    public void setNombre(String nombre) {
        super.setNombre(nombre);
    }

    @Override
    public void setCorreo(String correo) {
        super.setCorreo(correo);
    }

    public void setEdad(int edad) {
        if(edad < 15 || edad > 35){
            throw new IllegalArgumentException("La edad debe estar entre 15 y 35 años");
        }
        this.edad = edad;
    }

    public int getEdad() {return edad;}


    @Override
    public void obtenerRol() {


    }

    @Override
    public String toString() {
        return "nombre: "+ getNombre() +
                "edad: " + getEdad() +
                "correo: "+getCorreo();
    }
    @Override
    public void mostrarEstudiantes() {
        System.out.println("Nombre:" + getNombre());
        System.out.println("Correo:"+getCorreo());
        System.out.println("Edad: "+getEdad());
    }
}
