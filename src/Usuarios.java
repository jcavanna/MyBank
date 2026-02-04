
import java.util.*;
import java.util.regex.Pattern;

/**
 * ============================================================
 * C L A S E   U S U A R I O S
 * ============================================================
 * 
 * Descripción general:
 * --------------------
 * Esta clase representa a los usuarios del sistema bancario ICBC Argentina.
 * Cada objeto de la clase contiene los datos personales, bancarios y
 * de seguridad de un cliente.
 *
 * La clase incluye métodos de validación, generación de ID, manejo
 * de transferencias y control de datos.
 *
 * ============================================================
 * @author  Corti - Cavanna
 * @version 1.0
 * @date    26/10/2025
 * @since   2025
 * ============================================================
 * Clase que modela un usuario dentro del sistema bancario.
 * Contiene información personal, financiera y un historial de transferencias.
 */

public class Usuarios {

    // ============================
    //   ATRIBUTOS PRINCIPALES
    // ============================

    private String nombre;
    private String mail;
    private int edad;
    private long dni;
    private String provincia;
    private String localidad;
    private String direccion;
    private double saldo;
    private String password;
    private int id; // alias o identificador único del usuario
    private ArrayList<Transferencia> transfer;


    // ============================
    //   CONSTRUCTORES
    // ============================

    /**
     * Constructor principal con todos los datos del usuario.
     * Aplica validaciones a los parámetros recibidos.
     *
     * @param nombre     nombre completo del usuario.
     * @param mail       correo electrónico.
     * @param edad       edad del usuario (mayor de 18).
     * @param dni        número de documento (7 u 8 dígitos).
     * @param provincia  provincia de residencia.
     * @param localidad  localidad del usuario.
     * @param direccion  dirección de residencia.
     * @param password   contraseña de acceso (validada con criterios de seguridad).
     */
    public Usuarios(String nombre, String mail, int edad, long dni, 
                    String provincia, String localidad, String direccion, String password) {
        this.nombre = nombre;
        this.mail = validarMail(mail);
        this.edad = validarEdad(edad);
        this.dni = validarDni(dni);
        this.provincia = validarProvincia(provincia);
        this.localidad = validarLocalidad(localidad);
        this.direccion = direccion;
        this.password = validarPassword(password);   
        this.transfer = new ArrayList<>();
        this.id = randomId();
    }

    /** 
     * Constructor vacío para inicializaciones sin parámetros. 
     */
    public Usuarios() {}


    // ============================
    //   MÉTODOS DE VALIDACIÓN
    // ============================

    /**
     * Valida el formato del correo electrónico.
     * Repite la solicitud hasta que cumpla con el patrón estándar.
     *
     * @param mail correo electrónico ingresado por el usuario.
     * @return el correo validado y formateado correctamente.
     */
    public String validarMail(String mail) {
        Scanner sc = new Scanner(System.in);
        String regex = "^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,4}$";

        while (mail == null || !Pattern.matches(regex, mail)) {
            System.out.println(" Mail no válido o no asociado a una cuenta activa. Pruebe nuevamente.");   
            mail = sc.nextLine();
        }
        return mail;
    }

    /**
     * Valida que la edad esté en el rango permitido (18 a 120).
     *
     * @param edad valor numérico ingresado.
     * @return la edad si es válida, o -1 si está fuera del rango.
     */
    public int validarEdad(int edad) {
        if (edad < 18) {
            System.out.println("⚠ No se puede crear una cuenta si sos menor de 18 años.");
            return -1;
        } else if (edad > 120) {
            System.out.println("⚠ Edad no válida.");
            return -1;
        }
        return edad;
    }

    /**
     * Valida el DNI ingresado. Debe tener 7 u 8 dígitos numéricos.
     *
     * @param dni número de documento ingresado.
     * @return el DNI validado.
     */
    public long validarDni(long dni) {
        Scanner sc = new Scanner(System.in);
        String regex = "^[0-9]{7,8}$";

        while (!Pattern.matches(regex, String.valueOf(dni))) {
            System.out.println(" DNI incorrecto. Ingrese un DNI válido: "); 
            dni = sc.nextLong();
        }
        return dni;
    }

    /**
     * Verifica que la provincia ingresada exista dentro de las provincias argentinas.
     *
     * @param prov nombre de la provincia ingresada.
     * @return el nombre validado de la provincia.
     */
    public String validarProvincia(String prov) {
        Scanner sc = new Scanner(System.in);

        String[] provincias = {
            "Buenos Aires", "Catamarca", "Chaco", "Chubut", "Cordoba", "Corrientes", "Entre Rios",
            "Formosa", "Jujuy", "La Pampa", "La Rioja", "Mendoza", "Misiones", "Neuquen", "Rio Negro",
            "Salta", "San Juan", "San Luis", "Santa Cruz", "Santa Fe", "Santiago del Estero",
            "Tierra del Fuego", "Tucuman", "Ciudad Autonoma de Buenos Aires"
        };

        while (true) {
            if (prov == null || prov.trim().isEmpty()) {
                System.out.println(" Provincia vacía.");
            } else {
                for (String p : provincias) {
                    if (p.equalsIgnoreCase(prov.trim())) {
                        return prov.trim();
                    }
                }
                System.out.println(" Provincia no encontrada.");
            }

            System.out.print("Ingrese provincia nuevamente: ");
            prov = sc.nextLine();
        }
    }

    /**
     * Valida la localidad: no puede estar vacía ni superar los 35 caracteres.
     *
     * @param localidad nombre de la localidad ingresada.
     * @return la localidad validada (sin formato adicional).
     */
    public String validarLocalidad(String localidad) {
        if (localidad == null || localidad.isEmpty() || localidad.length() > 35) {
            System.out.println(" Localidad incorrecta (máximo 35 caracteres).");
        }
        return localidad;
    }

    /**
     * Verifica la complejidad de la contraseña.
     * Debe contener al menos una mayúscula, una minúscula, un número y mínimo 7 caracteres.
     *
     * @param pass contraseña ingresada por el usuario.
     * @return la contraseña validada que cumple los requisitos de seguridad.
     */
    public String validarPassword(String pass) {
        Scanner sc = new Scanner(System.in);
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{7,}$";

        while (!pass.matches(regex)) {
            System.out.println("La clave debe contener:");
            System.out.println("- Al menos 1 mayúscula");
            System.out.println("- Al menos 1 minúscula");
            System.out.println("- Al menos 1 número");
            System.out.println("- Mínimo 7 caracteres\n");
            System.out.print("Intente nuevamente: ");
            pass = sc.nextLine();
        }
        return pass;
    }

    /**
     * Genera un ID aleatorio de 4 dígitos entre 1000 y 9999.
     *
     * @return número entero que representa el nuevo ID generado.
     */
    public int randomId() {
        Random rand = new Random();
        return 1000 + rand.nextInt(9000); // genera un ID de 4 dígitos
    }


    // ============================
    //   GETTERS Y SETTERS
    // ============================

    /** @return el nombre del usuario. */
    public String getNombre() { return nombre; }

    /** @param nombre nuevo nombre del usuario. */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** @return el correo electrónico del usuario. */
    public String getMail() { return mail; }

    /** @param mail nuevo correo electrónico validado. */
    public void setMail(String mail) { this.mail = validarMail(mail); }

    /** @return la edad actual del usuario. */
    public int getEdad() { return edad; }

    /** @param edad nueva edad validada. */
    public void setEdad(int edad) { this.edad = validarEdad(edad); }

    /** @return el número de DNI. */
    public long getDni() { return dni; }

    /** @param dni nuevo DNI validado. */
    public void setDni(long dni) { this.dni = validarDni(dni); }

    /** @return la provincia registrada. */
    public String getProvincia() { return provincia; }

    /** @param provincia nueva provincia validada. */
    public void setProvincia(String provincia) { this.provincia = validarProvincia(provincia); }

    /** @return la localidad del usuario. */
    public String getLocalidad() { return localidad; }

    /** @param localidad nueva localidad validada. */
    public void setLocalidad(String localidad) { this.localidad = validarLocalidad(localidad); }

    /** @return la dirección de residencia. */
    public String getDireccion() { return direccion; }

    /** @param direccion nueva dirección del usuario. */
    public void setDireccion(String direccion) { this.direccion = direccion; }

    /** @return el saldo actual del usuario. */
    public double getSaldo() { return saldo; }

    /** @param saldo nuevo valor del saldo. */
    public void setSaldo(double saldo) { this.saldo = saldo; }

    /** @return la contraseña del usuario. */
    public String getPassword() { return password; }

    /** @param password nueva contraseña del usuario. */
    public void setPassword(String password) { this.password = password; }

    /** @return el identificador único (ID) del usuario. */
    public int getID() { return this.id; }

    /**
     * Asigna un nuevo ID aleatorio al usuario.
     * 
     * @param id valor simbólico ignorado; se genera uno internamente.
     */
    // Setter si querés modificarlo manualmente (aunque no es ideal)
    public void setID(int id) {this.id = id;}

    /** @return lista de transferencias asociadas al usuario. */
    public ArrayList<Transferencia> getTransfer() { return this.transfer; }

    /**
     * Agrega una nueva transferencia al historial del usuario.
     *
     * @param transferencia objeto {@link Transferencia} a agregar.
     */
    public void addTransfer(Transferencia transferencia) {
        this.transfer.add(transferencia);
    }
}
