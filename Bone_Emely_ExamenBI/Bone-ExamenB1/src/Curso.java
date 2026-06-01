import java.util.Map;

public class Curso implements Crud {
    private String nombreCurso;
    //Map calificaciones <String, Double>;


    @Override
    public void registrarEstudiante(String nombre, String correo) {
        if(correo==correo){
            throw new IllegalArgumentException("Este correo ya existe");
        };

    }

    @Override
    public void buscarEstudainte(String correo) {

    }

    @Override
    public void registrarNota(String correo, double nota) {
        if(nota > 0 || nota < 10){

        }

    }

    @Override
    public void actualizarNota(String correo, double nuevaNota) {

    }

    @Override
    public void eliminarNota(String correo) {

    }

    @Override
    public double promedioCurso() {
        return 0;
    }

    @Override
    public String mejorEstudiante() {
        return "";
    }
}
