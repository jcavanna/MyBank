
/**
 * ============================================================
 * 🧪 C L A S E P R U E B A
 * ============================================================
 *
 * Descripción general:
 * --------------------
 * Inicializa el sistema bancario ICBC Argentina para pruebas y demostración.
 * Crea múltiples usuarios con datos de ejemplo, los agrega al banco y lanza
 * el menú principal del sistema.
 *
 * No requiere método main; basta con instanciar:
 * 
 * <pre>{@code
 * new Prueba();
 * }</pre>
 *
 * ============================================================
 * 
 * @author Corti - Cavanna
 * @version 1.1
 * @date 26/10/2025
 * @since 2025
 *        ============================================================
 */

public class Prueba {

        /**
         * Constructor que inicializa el banco, carga usuarios de ejemplo
         * y ejecuta el menú principal.
         */
        public Prueba() {

                Banco banco = new Banco();

                // ================================
                // USUARIOS DE EJEMPLO
                // ================================

                Usuarios u1 = new Usuarios("Elías", "eliascorti00@gmail.com", 20, 46368352,
                                "Buenos Aires", "Rosario", "Calle Falsa 123", "Pass123");
                u1.setID(u1.randomId());
                u1.setSaldo(10000);

                Usuarios u2 = new Usuarios("Joaquín Cavanna", "jcavanna14@gmail.com", 30, 42923159,
                                "Cordoba", "Córdoba Capital", "Av Siempre Viva 456", "Clave456");
                u2.setID(u2.randomId());
                u2.setSaldo(15000);

                Usuarios u3 = new Usuarios("María González", "maria.g@gmail.com", 28, 40987412,
                                "Santa Fe", "Rafaela", "San Martín 234", "Mpass987");
                u3.setID(u3.randomId());
                u3.setSaldo(7500);

                Usuarios u4 = new Usuarios("Lucas Fernández", "lucasf@gmail.com", 35, 37945821,
                                "Mendoza", "Godoy Cruz", "Belgrano 890", "LucF123");
                u4.setID(u4.randomId());
                u4.setSaldo(22000);

                Usuarios u5 = new Usuarios("Sofía Morales", "sofia.m@gmail.com", 25, 45897421,
                                "Entre Rios", "Paraná", "9 de Julio 1500", "SofiM22");
                u5.setID(u5.randomId());
                u5.setSaldo(13000);

                Usuarios u6 = new Usuarios("Matías Pérez", "matiasp@gmail.com", 27, 44123567,
                                "Chubut", "Trelew", "Alem 1111", "Mati007");
                u6.setID(u6.randomId());
                u6.setSaldo(5000);

                Usuarios u7 = new Usuarios("Valentina Ruiz", "valen.ruiz@gmail.com", 22, 47896325,
                                "Misiones", "Posadas", "Lavalle 210", "ValRuiz9");
                u7.setID(u7.randomId());
                u7.setSaldo(9500);

                Usuarios u8 = new Usuarios("Ignacio López", "nacho.l@gmail.com", 32, 40258743,
                                "Salta", "Salta Capital", "Guemes 750", "Nacho321");
                u8.setID(u8.randomId());
                u8.setSaldo(18500);

                Usuarios u9 = new Usuarios("Camila Duarte", "cami.d@gmail.com", 29, 41874569,
                                "Corrientes", "Corrientes Capital", "Perón 234", "Cami456");
                u9.setID(u9.randomId());
                u9.setSaldo(11800);

                Usuarios u10 = new Usuarios("Bruno Castro", "brunoc@gmail.com", 24, 46985123,
                                "La Pampa", "Santa Rosa", "Italia 456", "BrunoC99");
                u10.setID(u10.randomId());
                u10.setSaldo(6400);

                // ================================
                // REGISTRO DE USUARIOS
                // ================================
                banco.setUsuarios(u1);
                banco.setUsuarios(u2);
                banco.setUsuarios(u3);
                banco.setUsuarios(u4);
                banco.setUsuarios(u5);
                banco.setUsuarios(u6);
                banco.setUsuarios(u7);
                banco.setUsuarios(u8);
                banco.setUsuarios(u9);
                banco.setUsuarios(u10);

                // ================================
                // MOSTRAR USUARIOS CARGADOS
                // ================================
                /**
                 * 
                 * System.out.println("\n==================================================");
                 * System.out.println(" Usuarios registrados en el Banco ICBC Argentina");
                 * System.out.println("==================================================");
                 * for (Usuarios u : banco.getUsuarios()) {
                 * System.out.println("Nombre: " + u.getNombre());
                 * System.out.println("Mail: " + u.getMail());
                 * System.out.println("DNI: " + u.getDni());
                 * System.out.println("Password: " + u.getPassword());
                 * System.out.println("ID (alias): " + u.getID());
                 * System.out.println("Saldo: $" + u.getSaldo());
                 * System.out.println("--------------------------------------------------");
                 * }
                 */
                // ================================
                // EJECUCIÓN DEL MENÚ PRINCIPAL
                // ================================
                banco.menu();

                System.out.println("\n Programa finalizado. Gracias por usar el Banco ICBC ARGENTINA.");
        }

        public static void main(String[] args) {
                new Prueba();
        }

}
