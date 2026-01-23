package ganaderiaDAO;

import ganaderiaConexion.ConexionBBDD;
import ganaderiaModel.Animal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class AnimalDAO {
	public List<Animal> listarAnimales() {
		List<Animal> lista = new ArrayList<>();
		String sql = "SELECT * FROM animal";
		
		try (Connection con = ConexionBBDD.obtenerConexion();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            
	            while (rs.next()) {
	                Animal a = new Animal();
	                a.setIdAnimal(rs.getInt("id_animal"));
	                a.setCrotal(rs.getString("crotal"));
	                a.setNombre(rs.getString("nombre"));
	                a.setRaza(rs.getString("raza"));
	                // ... rellena los demás campos ...
	                lista.add(a);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return lista;	
	}
}
