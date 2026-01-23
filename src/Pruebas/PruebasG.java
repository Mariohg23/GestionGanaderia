package Pruebas;

public class PruebasG {

	public static void main(String[] args) {
        try {
            // Intentamos cargar la clase del Driver de Oracle
            Class.forName("oracle.jdbc.driver.OracleDriver");
            System.out.println("✅ ¡Perfecto! El driver ha sido detectado.");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Error: No se encuentra el driver en el Classpath.");
            e.printStackTrace();
        }
    }

}
