public abstract class Persona {
    private String nombre;
    private String correo;


    public Persona(String nombre, String correo){
        this.nombre=nombre;
        this.correo=correo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }
    public void setNombre(String nombre) {
        try {
            if(!nombre.trim().isEmpty()){
                this.nombre = nombre;
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
    }

    public void setCorreo(String correo) {

        if(correo==null || correo.trim().isEmpty()){
            throw new IllegalArgumentException("El correo no puede estar vacio");
        }
        if(correo.endsWith("@")){
            throw new IllegalArgumentException("El correo debe tener @");
        }
        this.correo = correo;
    }


    public abstract void obtenerRol();
    public abstract String toString();
    public abstract void mostrarEstudiantes();

}
