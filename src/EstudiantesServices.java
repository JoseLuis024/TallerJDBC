import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EstudiantesServices {

    public void obtenerTodosEstudiantes(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Estudiantes";
        try (PreparedStatement stm = conn.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {
            System.out.println("\n--- Lista de Estudiantes ---");
            while (rs.next()) {
                int id = rs.getInt("IdEstudiante");
                String nombre = rs.getString("Nombre");
                String apellido = rs.getString("Apellido");
                String correo = rs.getString("Correo");
                int edad = rs.getInt("Edad");
                String estadoCivil = rs.getString("EstadoCivil");
                System.out.printf("IdEstudiante: %d, Nombre: %s %s, Correo: %s, Edad: %d, Estado Civil: %s%n",
                        id, nombre, apellido, correo, edad, estadoCivil);
            }
        }
    }

    public void insertarEstudianteConValores(Connection conn) throws SQLException {
        try (Scanner in = new Scanner(System.in)) {
            System.out.print("Digite nombre del estudiante: ");
            String nombre = in.nextLine();
            System.out.print("Digite apellido del estudiante: ");
            String apellido = in.nextLine();
            System.out.print("Digite correo del estudiante: ");
            String correo = in.nextLine();
            System.out.print("Digite edad del estudiante: ");
            int edad = in.nextInt();
            in.nextLine(); 
            System.out.print("Digite estado civil del estudiante (SOLTERO, CASADO, VIUDO, UNION_LIBRE, DIVORCIADO): ");
            String estadoCivil = in.nextLine();

            String sql = "INSERT INTO Estudiantes (Nombre, Apellido, Correo, Edad, EstadoCivil) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement stm = conn.prepareStatement(sql)) {
                stm.setString(1, nombre);
                stm.setString(2, apellido);
                stm.setString(3, correo);
                stm.setInt(4, edad);
                stm.setString(5, estadoCivil.toUpperCase());
                int rowsAffected = stm.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Registro insertado de forma correcta.");
                } else {
                    System.out.println("Fallo en la insercion.");
                }
            }
        }
    }

    public void actualizarEstudiantesConValores(Connection conn) throws SQLException {
        try (Scanner in = new Scanner(System.in)) {
            System.out.print("Digite el Id del estudiante a actualizar: ");
            int id = in.nextInt();
            in.nextLine();
            System.out.print("Digite el nuevo estado civil (SOLTERO, CASADO, VIUDO, UNION_LIBRE, DIVORCIADO): ");
            String estadoCivil = in.nextLine();

            String sql = "UPDATE Estudiantes SET EstadoCivil=? WHERE IdEstudiante=?";
            try (PreparedStatement stm = conn.prepareStatement(sql)) {
                stm.setString(1, estadoCivil.toUpperCase());
                stm.setInt(2, id);
                int rowsAffected = stm.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Registro actualizado de forma correcta.");
                } else {
                    System.out.println("Fallo en la actualizacion. Verifique el ID o el valor.");
                }
            }
        }
    }

    public void eliminarEstudiantesConValores(Connection conn) throws SQLException {
        try (Scanner in = new Scanner(System.in)) {
            System.out.print("Digite el id del estudiante a eliminar: ");
            int id = in.nextInt();

            String sql = "DELETE FROM Estudiantes WHERE IdEstudiante=?";
            try (PreparedStatement stm = conn.prepareStatement(sql)) {
                stm.setInt(1, id);
                int rowsAffected = stm.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Registro eliminado de forma correcta.");
                } else {
                    System.out.println("Eliminacion fallida. El registro con el ID " + id + " no existe.");
                }
            }
        }
    }

    public void vaciarTablaEstudiantes(Connection conn) throws SQLException {
        String sql = "TRUNCATE TABLE Estudiantes";
        try (Statement stm = conn.createStatement()) {
            stm.execute(sql);
            System.out.println("La tabla Estudiantes ha sido vaciada.");
        }
    }
}