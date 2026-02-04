package Pruebas;

import ganaderiaDAO.AnimalDAO;
import ganaderiaDAO.ParcelaDAO;
import ganaderiaModel.Animal;
import ganaderiaModel.Parcela;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class PruebaFuncionalidadConexion {
	
	public static void lista() {
        System.out.println("--- Iniciando consulta de animales ---");
        
        AnimalDAO dao = new AnimalDAO();
        ParcelaDAO daoParcela = new ParcelaDAO();
        List<Animal> misVacas = dao.listarAnimales();
        
        if (misVacas.isEmpty()) {
            System.out.println("⚠️ No se encontraron animales en la base de datos.");
        } else {
            for (Animal a : misVacas) {
                System.out.println("Vaca encontrada: " + a.getNombre() + 
                                   " | Crotal: " + a.getCrotal() + 
                                   " | Raza: " + a.getRaza() + " | ID: " + a.getIdAnimal() + "| Parcela: " + daoParcela.obtenerNombrePorId(a.getIdParcela()));
            }
        }
	}
	
	public static void crear(Scanner read) {
		AnimalDAO animalDAO = new AnimalDAO();
		
		System.out.println("Introduce Crotal del nuevo animal:");
		String newCrotal = read.nextLine();
		
		System.out.println("Introduce Nombre del nuevo animal:");
		String newNombre = read.nextLine();
		
		System.out.println("Introduce Raza del nuevo animal:");
		String newRaza = read.nextLine();
		
		String newSexo = "";
		do {
		System.out.println("Introduce Sexo (H/M) del nuevo animal:");
		newSexo = read.nextLine();
		} while ((!newSexo.equalsIgnoreCase("H")) && (!newSexo.equalsIgnoreCase("M")));
		
		System.out.println("Introduce Observaciones del nuevo animal:");
		String newObservaciones = read.nextLine();
		
		System.out.println("Introduce Numero Parcela del nuevo animal:");
		int newParcela = Integer.parseInt(read.nextLine());
		
		System.out.println("Introduce tipo de animal(Vaca, Toro, Becerro...:");
		String newTipoAnimal = read.nextLine();
		
		System.out.println("Introduce estado de animal(Activo, Vendido, Muerto...):");
		String newEstado = read.nextLine();
		
		System.out.println("Introduce origen de animal(Criado, Comprado...):");
		String newOrigen = read.nextLine();
		
		//Gestion fehca
		
		System.out.println("Introduce fecha en estilo (dd/mm/yyy) o pulsa Enter para fecha de hoy");
		String fechaInput = read.nextLine();
		Date fechaNacimiento;
		
		try {
			if(fechaInput.isEmpty()) {
				fechaNacimiento = new Date();
			} else {
				fechaNacimiento = new SimpleDateFormat("dd/MM/yyyy").parse(fechaInput);
			}
		} catch (Exception e) {
			System.out.println("Error en formato, usando fecha actual.");
			fechaNacimiento = new Date();
		}
		
		System.out.println("Introduciendo fecha de alta actual...");
		Date newFechaAlta = new Date();
		
    
    System.out.println("--- Iniciando Creación de animales ---");
    int idAnimal = 0;
	Animal nuevaVaca = new Animal(idAnimal, newCrotal, newNombre, newRaza, newSexo, fechaNacimiento, newObservaciones, newParcela, newTipoAnimal, newEstado, newOrigen, newFechaAlta);    
    if(animalDAO.insertar(nuevaVaca)) {
        System.out.println("✅ ¡Vaca '" + newNombre + "' insertada con éxito en Oracle!");
    } else {
        System.out.println("❌ Error: Puede que el Crotal ya exista o la parcela no sea válida.");
    }
	}
    
    public static void borrar (Scanner read) {
    	System.out.println("Introduce crotal de la vaca que quieres elimiar:");
    	AnimalDAO borrarDAO = new AnimalDAO();
    	String borrarCrotal;
    
    	borrarCrotal = read.nextLine();    
    	borrarDAO.eliminar(borrarCrotal);
    }
    
    public static void cambiarPrao(Scanner read) {
    	ParcelaDAO pDAO = new ParcelaDAO();
    	AnimalDAO aDAO = new AnimalDAO();
    	
    	System.out.println("---MOVIMIENTO DE GANADO---");
    	
    	//MOSTRAMOS ID DE PARCELAS DISPONIBLES PARA QUE EL USUARIO VEA EL NUMERO A INTRODUCIR
    	System.out.println("Mostrando parcelas disponibles: ");
    	//BUCLE FOR PARA SACAR UNA POR UNA LAS PARCELAS
    	List<Parcela> lista = pDAO.listarParcelas();
    	for (int i = 0; i < lista.size(); i++) {
    		System.out.println(lista.get(i).toString());
    	}
    	
    	System.out.println("Introduce el crotal del animal a mover:");
    	String crotal = read.nextLine();
    	
    	System.out.println("Introduce el ID de la nueva parcela: ");
    	int nuevaParcela = Integer.parseInt(read.nextLine());
    	
    	//PARA EJECUTAR EL CAMBIO:
    	if (aDAO.actualizarParcela(crotal, nuevaParcela)) {
    		System.out.println("✅ ¡Vaca movida con éxito!");
    	} else {
    		System.out.println("❌ Error; Verifica el crotal o que el ID de la parcela sea correcto.");
    	}
    }
    
    public static void listarParcela() {
    	ParcelaDAO pDAO = new ParcelaDAO();
    	
    	//MOSTRAMOS ID DE PARCELAS DISPONIBLES PARA QUE EL USUARIO VEA EL NUMERO A INTRODUCIR
    	System.out.println("Mostrando parcelas disponibles: ");
    	//BUCLE FOR PARA SACAR UNA POR UNA LAS PARCELAS
    	List<Parcela> lista = pDAO.listarParcelas();
    	
    	
        if (lista.isEmpty()) {
            System.out.println("⚠️ No se encontraron parcelas en la base de datos.");
        } else {
        	for (int i = 0; i < lista.size(); i++) {
        		System.out.println(lista.get(i).toString());
        	}
            }
        }
    	
    
    
    public static void insertarParcela(Scanner read) {
    	ParcelaDAO pDAO = new ParcelaDAO();
    	Parcela p = new Parcela();
    	
    	System.out.println("---REGISTRO DE NUEVA PARCELA---");
    	
    	System.out.println("Nombre de la nueva parcela: ");
    	p.setNombre(read.nextLine());
    	
    	System.out.println("Ubicación de la nueva parcela: ");
    	p.setUbicacion(read.nextLine());
    	
    	System.out.println("Descripción de la nueva parcela: ");
    	p.setDescripcion(read.nextLine());
    	
    	//LLAMO AL DAO Y COMPRUEBO QUE FUNCIONE
    	if (pDAO.insertarParcela(p)) {
    		System.out.println("✅ Parcela registrada correctamente.");
    	} else {
    		System.out.println("❌ Error al registrar la parcela.");
    	}
    }
 
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in); // Un único Scanner para todo 
        String respuesta = "";
        
        do {
            System.out.println("--- GESTIÓN GANADERA ---");
            System.out.println("L - Listar animales");
            System.out.println("A - Añadir animal");
            System.out.println("C - Cambiar parcela");
            System.out.println("B - Borrar animal");
            System.out.println("P - Insertar Parcela");
            System.out.println("LP - Listar Parcelas");
            System.out.println("S - Salir");
            System.out.print("Seleccione una opción: ");
            
            respuesta = read.nextLine().toUpperCase(); // Usamos nextLine para evitar fallos de buffer

            switch (respuesta) {
                case "L":
                    lista(); // Este no necesita scanner porque no pide datos
                    break;
                case "A":
                    crear(read); // Le pasamos nuestra "herramienta" read
                    break;
                case "C":
                    cambiarPrao(read); 
                    break;
                case "B":
                    borrar(read); 
                    break;  
                case "P":
                    insertarParcela(read);
                    break;
                case "LP":
                	listarParcela();
                	break;
                case "S":
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("⚠️ Opción no válida.");
            }
        } while (!respuesta.equals("S"));
        
        read.close(); // Solo se cierra al final de todo
    }
}
