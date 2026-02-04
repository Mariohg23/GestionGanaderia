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
	                a.setSexo(rs.getString("sexo"));
	                a.setIdParcela(rs.getInt("id_parcela"));
	                lista.add(a);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return lista;	
	}

	public boolean insertar(Animal a) {
		String sql = "INSERT INTO animal (crotal, nombre, raza, sexo, fecha_nacimiento, observaciones, id_parcela) VALUES (?, ?, ?, ?, ?, ?, ?)";
		try (Connection con = ConexionBBDD.obtenerConexion();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1,  a.getCrotal());
			ps.setString(2,  a.getNombre());
			ps.setString(3,  a.getRaza());
			ps.setString(4,  a.getSexo());
			// Sentencia especial para convertir fecha java a fecha SQL
			ps.setDate(5,  new java.sql.Date(a.getFechaNacimiento().getTime()));
			ps.setString(6,  a.getObservaciones());
			ps.setInt(7,  a.getIdParcela());
			ps.setString(8, a.getTipoAnimal());
            ps.setString(9, a.getEstado());
            ps.setString(10, a.getOrigen());
            ps.setDate(11, new java.sql.Date(a.getFechaAlta().getTime()));
			
			return ps.executeUpdate() > 0; //Devuelve true si se inserto algo
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		} 
	}
	
	public boolean eliminar (String crotalEliminado) {
		String sql = "DELETE FROM animal WHERE crotal = ?";
		try (Connection con = ConexionBBDD.obtenerConexion();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, crotalEliminado);
			return ps.executeUpdate() > 0; //Devuelve true si se inserto algo
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
		
		// Metodo para actualizar parcela
	    public boolean actualizarParcela(String crotal, int nuevoIdParcela) {
	        String sql = "UPDATE animal SET id_parcela = ? WHERE crotal = ?";
	        try (Connection con = ConexionBBDD.obtenerConexion();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, nuevoIdParcela);
	            ps.setString(2, crotal);
	            return ps.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	}
}
		



