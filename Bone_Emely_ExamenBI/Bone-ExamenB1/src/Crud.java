public interface Crud {
	void registrarEstudiante(String nombre, String correo);
	void buscarEstudainte(String correo);
    void registrarNota(String correo, double nota);
	void actualizarNota(String correo, double nuevaNota);
	void eliminarNota(String correo);
	double promedioCurso();
	String mejorEstudiante();
}
