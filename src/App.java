import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    static String url = "jdbc:mysql://localhost:3306/Testbd";
    static String userName = "root";
    static String password = "051024";

    public static void main(String[] args) {
        Connection conn = null;
        Scanner in = new Scanner(System.in);
        int opcion;

        try {
            conn = DriverManager.getConnection(url, userName, password);
            System.out.println("Conexión exitosa!");

            EstudiantesServices servicio = new EstudiantesServices();

            do {
                System.out.println("\n--- Menú de Opciones ---");
                System.out.println("1. Listar estudiantes");
                System.out.println("2. Insertar un estudiante");
                System.out.println("3. Actualizar un estudiante");
                System.out.println("4. Eliminar un estudiante");
                System.out.println("5. Vaciar toda la tabla");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");

                opcion = in.nextInt();
                in.nextLine(); // Esta línea es la clave para resolver el error.

                switch (opcion) {
                    case 1 -> servicio.obtenerTodosEstudiantes(conn);
                    case 2 -> servicio.insertarEstudianteConValores(conn);
                    case 3 -> servicio.actualizarEstudiantesConValores(conn);
                    case 4 -> servicio.eliminarEstudiantesConValores(conn);
                    case 5 -> servicio.vaciarTablaEstudiantes(conn);
                    case 0 -> System.out.println("Saliendo de la aplicación...");
                    default -> System.out.println("Opción no válida. Intente de nuevo.");
                }
            } while (opcion != 0);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            in.close();
        }
    }
}