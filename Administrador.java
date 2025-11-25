public class Administrador extends Usuario {

    private String horario_trabajo;

    public Administrador(String nombre, int id, String password) {
        super(nombre, id, password);
    }

    public void setHorarioTrabajo(String horario) {
        this.horario_trabajo = horario;
    }

    public String getHorarioTrabajo() {
        return horario_trabajo;
    }

    public void modificar_nota() {
        System.out.println("Modificando nota...");
    }

    public void eliminar_nota() {
        System.out.println("Eliminando nota...");
    }

    public void asignar_permisos() {
        System.out.println("Asignando permisos a usuarios...");
    }

    public void agregar_usuarios() {
        System.out.println("Agregando usuario...");
    }

    public void eliminar_usuario() {
        System.out.println("Eliminando usuario...");
    }

    public void crear_nota() {
        System.out.println("Creando nota...");
    }

    public void ver_lista_usuarios() {
        System.out.println("Mostrando lista de usuarios...");
    }
}
