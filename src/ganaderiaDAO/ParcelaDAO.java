package ganaderiaDAO;

import ganaderiaConexion.ConexionBBDD;
import ganaderiaModel.Parcela;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParcelaDAO {
	
	public List<Parcela> listarParcelas() {
		List<Parcela> lista = new ArrayList<>();
		String sql = "SELECT * FROM parcela";
		
		try (Connection con = ConexionBBDD.obtenerConexion();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            
	            while (rs.next()) {
	                Parcela p = new Parcela();
	                p.setIdParcela(rs.getInt("id_parcela"));
	                p.setNombre(rs.getString("nombre"));
	                p.setUbicacion(rs.getString("ubicacion"));
	                p.setDescripcion(rs.getString("descripcion"));
	                lista.add(p);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return lista;	
	}
	
	public boolean insertarParcela(Parcela p) {
		String sql = "INSERT INTO parcela (nombre, ubicacion, descripcion) VALUES (?, ?, ?)";
		try (Connection con = ConexionBBDD.obtenerConexion();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1,  p.getNombre());
			ps.setString(2,  p.getUbicacion());
			ps.setString(3,  p.getDescripcion());

			
			return ps.executeUpdate() > 0; //Devuelve true si se inserto algo
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		} 
	}
	
	public boolean eliminarParcela (String nombreEliminado) {
		String sql = "DELETE FROM parcela WHERE nombre = ?";
		try (Connection con = ConexionBBDD.obtenerConexion();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, nombreEliminado);
			return ps.executeUpdate() > 0; //Devuelve true si se inserto algo
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public String obtenerNombrePorId(int id) {
		String sql = "SELECT nombre FROM parcela where id_parcela = ?";
		try (Connection con = ConexionBBDD.obtenerConexion();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				return rs.getString("nombre");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "Sin Parcela"; //Por si el id no existe
	}

}
