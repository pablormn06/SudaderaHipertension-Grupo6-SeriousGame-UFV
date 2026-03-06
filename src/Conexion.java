
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LABORATORIOS
 */
public class Conexion {
    
    private static final String CONTROLADOR = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3305/tienda_sudaderas"; // <-- CAMBIA ESTO
    private static final String USUARIO = "root";
    private static final String CLAVE = "root"; // Pon tu contraseña si tienes

    public static Connection conectar() {
        Connection conexion = null;
        try {
            // 2. Cargar el driver que acabas de añadir
            Class.forName(CONTROLADOR);
            // 3. Establecer la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            System.out.println("✅ ¡Conexión establecida con éxito!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Error al cargar el driver: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }
        return conexion;
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
