public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("Juan", 123, "hola");
        usuario.logear();
        usuario.leerNota();

        Administrador admin = new Administrador("Admin", 1, "adminpass");
        admin.logear();
        admin.crear_nota();

        Profesor profe = new Profesor("Carlos", 55, "prof123", "Matemáticas", "8am - 12pm");
        profe.administrar_notas();

        Estudiante estudiante = new Estudiante("Laura", 10, "laura123", "1pm - 5pm", "Grupo A");
        estudiante.subir_trabajos();
    }
}
