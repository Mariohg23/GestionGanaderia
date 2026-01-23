package ganaderiaConexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBBDD {
	private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String USER = "c##mario";
	private static final String PASS = "mario";
	
	public static Connection obtenerConexion() {
		Connection con = null;
		try {
			con = DriverManager.getConnection(URL, USER, PASS);
		} catch (SQLException e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }
        return con;
	}
}
