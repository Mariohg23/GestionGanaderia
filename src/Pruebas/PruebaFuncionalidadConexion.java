package Pruebas;

import ganaderiaDAO.AnimalDAO;
import ganaderiaModel.Animal;
import java.util.List;

public class PruebaFuncionalidadConexion {

	public static void main(String[] args) {
        
        System.out.println("--- Iniciando consulta de animales ---");
        
        AnimalDAO dao = new AnimalDAO();
        List<Animal> misVacas = dao.listarAnimales();
        
        if (misVacas.isEmpty()) {
            System.out.println("⚠️ No se encontraron animales en la base de datos.");
        } else {
            for (Animal a : misVacas) {
                System.out.println("Vaca encontrada: " + a.getNombre() + 
                                   " | Crotal: " + a.getCrotal() + 
                                   " | Raza: " + a.getRaza());
            }
        }
    }
}
