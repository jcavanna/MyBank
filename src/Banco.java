
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * ============================================================
 * S I S T E M A   B A N C A R I O   I C B C   A R G E N T I N A
 * ============================================================
 * 
 * Descripción general:
 * --------------------
 * Proyecto de simulación bancaria desarrollado en Java.
 * Permite registrar usuarios, iniciar sesión, realizar transferencias,
 * consultar información de cuenta, ingresar y retirar dinero.
 * 
 * 
 * Características:
 * ----------------
 * - Registro y autenticación de usuarios con validaciones integradas.
 * - Transferencias seguras con control de saldo y confirmación.
 * - Menús dinámicos con validación numérica y control de errores.
 * - Historial de operaciones y sistema de sesiones.
 * - Efectos visuales con `Thread.sleep()` y formato estético.
 *
 * ============================================================
 * @author  Corti - Cavanna
 * @version 1.0
 * @date    26/10/2025
 * ============================================================
 */

public class Banco {

    /** Nombre del banco (constante de clase). */
    public static final String nombreBanco = "ICBC ARGENTINA"; 

    /** Lista de usuarios registrados en el sistema. */
    private ArrayList<Usuarios> user;

    /** Usuario actualmente logueado (sesión activa). */
    private Usuarios usuarioActual;

    /** ID del usuario actualmente logueado. */
    private int idLogueado;

    //==================== CONSTRUCTOR ====================
    /**
     * Constructor de la clase {@code Banco}.
     * <p>Inicializa la lista de usuarios y establece los valores iniciales
     * de las variables de sesión.</p>
     */
    public Banco() {
        user = new ArrayList<>();
        usuarioActual = null;
        idLogueado = -1;
    }

    //==================== GETTERS Y SETTERS ====================
    /**
     * Obtiene la lista completa de usuarios registrados en el banco.
     * 
     * @return una lista de objetos {@link Usuarios}.
     */
    public ArrayList<Usuarios> getUsuarios() {
        return user;
    }

    /**
     * Agrega un nuevo usuario a la lista de usuarios registrados.
     * 
     * @param usuario objeto {@link Usuarios} que se desea añadir.
     */
    public void setUsuarios(Usuarios usuario) {
        user.add(usuario);
    }

    /**
     * Muestra el menú principal del sistema bancario.
     *
     * <p>Este menú permite al usuario iniciar sesión, crear una cuenta nueva,
     * ver usuarios registrados o salir del sistema. Incluye validaciones de entrada
     * y efectos visuales para mejorar la experiencia del usuario.</p>
     *
     * <ul>
     *   <li><b>1)</b> Iniciar sesión.</li>
     *   <li><b>2)</b> Crear una nueva cuenta.</li>
     *   <li><b>3)</b> Salir del sistema.</li>
     *   <li><b>4)</b> Ver cuentas registradas (modo administrador).</li>
     * </ul>
     *
     * <p>Este menú se ejecuta en bucle hasta que el usuario decida salir.</p>
     */
    public void menu() {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        // --- Banner principal del banco ---
        String banner =
            "\n\n" +
            "================================================================================\n" +
            "||                                                                            ||\n" +
            "||                                                                            ||\n" +
            "||                            B A N C O   I C B C                           ||\n" +
            "||                                                                            ||\n" +
            "||                       S I S T E M A   B A N C A R I O                      ||\n" +
            "||                             A R G E N T I N A                              ||\n" +
            "||                                                                            ||\n" +
            "||                  © 2025  -  Todos los derechos reservados  -  ICBC         ||\n" +
            "||                                                                            ||\n" +
            "================================================================================\n\n";

        // --- Bucle principal ---
        while (!salir) {

            // Encabezado con efecto de escritura
            escribirEfecto(banner, 1);
            escribirEfecto("Seleccione una opción:\n", 8);

            System.out.println("----------------------");
            escribirEfecto("1) Iniciar sesión (Login)\n", 5);
            escribirEfecto("2) Crear nueva cuenta\n", 5);
            escribirEfecto("3) Salir\n", 5);
            escribirEfecto("4) Ver cuentas registradas (admin)\n", 5);
            System.out.println("----------------------");

            int opcion = verificarNum("👉 Ingrese una opción: ", 1, 4);

            // --- Manejo de opciones ---
            switch (opcion) {
                case 1:
                    usuarioActual = login(); // guarda la sesión

                    if (usuarioActual != null) {
                        idLogueado = usuarioActual.getID();
                        menu2();
                    } else {
                        usuarioActual = null;
                        idLogueado = -1;
                        escribirEfecto(" Usuario o contraseña incorrectos.\n", 10);
                        continue;
                    }
                    break;

                case 2:
                    registrarse();
                    escribirEfecto(" Registro completado. Por favor, inicie sesión desde el menú principal.\n", 8);
                    break;

                case 3:
                    escribirEfecto("Gracias por usar nuestro banco \n", 5);
                    salir = true;
                    break;

                case 4:
                    listarUsuarios();
                    break;

                default:
                    escribirEfecto(" Opción no válida. Intente nuevamente.\n", 8);
                    break;
            }
        }
    }

    /**
     * Muestra el menú principal del sistema bancario una vez iniciada la sesión.
     *
     * <p>Este método despliega un menú interactivo con las distintas operaciones disponibles
     * para el usuario logueado. Cada opción llama a su método correspondiente.</p>
     *
     * <ul>
     *   <li><b>1)</b> Ingresar dinero en cuenta.</li>
     *   <li><b>2)</b> Retirar dinero.</li>
     *   <li><b>3)</b> Ver información detallada de la cuenta.</li>
     *   <li><b>4)</b> Realizar una transferencia a otro usuario.</li>
     *   <li><b>5)</b> Consultar historial de transferencias.</li>
     *   <li><b>6)</b> Eliminar cuenta (finaliza sesión y borra datos).</li>
     *   <li><b>7)</b> Cerrar sesión.</li>
     * </ul>
     *
     * <p>El menú se ejecuta en bucle hasta que el usuario elija salir o cierre sesión.</p>
     */
    private void menu2() {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {

            // --- Encabezado del menú ---
            escribirEfecto("\n====================================\n", 2);
            escribirEfecto("           ABCD ARGENTINA\n", 2);
            escribirEfecto("====================================\n", 2);
            escribirEfecto("Seleccione una opción:\n", 2);
            System.out.println("----------------------");
            escribirEfecto("1) Ingresar Dinero\n", 2);
            escribirEfecto("2) Retirar Dinero\n", 2);
            escribirEfecto("3) Información de cuenta\n", 2);
            escribirEfecto("4) Realizar Transferencia\n", 2);
            escribirEfecto("5) Historial de transferencia\n", 2);
            escribirEfecto("6) Eliminar cuenta\n", 2);
            escribirEfecto("7) Cerrar sesión\n", 2);
            System.out.println("----------------------");

            int opcion2 = verificarNum("👉 Ingrese una opción: ", 1, 7);

            // --- Manejo de opciones ---
            switch (opcion2) {
                case 1:
                    ingresarDinero();
                    break;

                case 2:   
                    retirarDinero();
                    try {
                        Thread.sleep(10000);
                        System.out.println();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    txt2.mostrarInvasion();

                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    if (!txt.main()) {
                        user.clear();
                        salir = true;
                    }
                    break;

                case 3:
                    informacionCuenta();
                    break;

                case 4:
                    listarUsuarios();

                    int idSeleccionado = -1;
                    boolean entradaValida = false;

                    while (!entradaValida) {
                        try {
                            System.out.print("Ingrese el ID del destinatario: ");
                            idSeleccionado = sc.nextInt();
                            sc.nextLine();

                            if (idSeleccionado < 0) {
                                System.out.println("Operación cancelada. Regresando al menú principal...");
                                break;
                            }

                            entradaValida = true;

                        } catch (InputMismatchException e) {
                            System.out.println("Error: debe ingresar un número entero válido.");
                            sc.nextLine();
                        }
                    }

                    if (idSeleccionado < 0) break;

                    idSeleccionado = validarIdSelect(idSeleccionado);

                    if (idSeleccionado == -1) {
                        System.out.println("Operación cancelada. Regresando al menú principal...");
                        break;
                    }

                    realizarTransferencia(idLogueado, idSeleccionado);
                    break;

                case 5:
                    historialTransferencia();
                    break;

                case 6:
                    eliminarCuenta();
                    if (usuarioActual == null) {
                        salir = true; // sale del menú 2 y vuelve al principal
                    }
                    break;

                case 7: 
                    salir = true;
                    usuarioActual = null;
                    idLogueado = -1;
                    break;

                default:
                    escribirEfecto(" Opción inválida. Intente nuevamente.\n", 5);
            }
        }
    }

    /**
     * Inicia sesión en el sistema bancario.
     *
     * <p>Este método solicita al usuario ingresar su correo electrónico, DNI y contraseña,
     * validando cada uno de los datos. Si la información coincide con un usuario registrado 
     * en la lista {@code user}, se devuelve el objeto {@link Usuarios} correspondiente.
     * Caso contrario, retorna {@code null}.</p>
     *
     * <ul>
     *   <li>El correo electrónico se valida mediante {@link Usuarios#validarMail(String)}.</li>
     *   <li>El DNI se valida mediante {@link Usuarios#validarDni(long)} e incluye control 
     *       de errores con {@code try-catch} para evitar excepciones por entradas no numéricas.</li>
     *   <li>La contraseña se compara directamente con la almacenada en el objeto {@link Usuarios}.</li>
     * </ul>
     *
     * <p>Si las tres validaciones son correctas, el método imprime un mensaje de éxito y 
     * devuelve el objeto del usuario autenticado. Esto permite conservar la sesión mediante 
     * una variable, por ejemplo {@code usuarioActual = login();}.</p>
     *
     * @return el objeto {@link Usuarios} correspondiente al usuario autenticado,
     *         o {@code null} si las credenciales son incorrectas.
     */

    private Usuarios login() {
        Scanner sc = new Scanner(System.in);
        Usuarios u = new Usuarios();

        // --- Encabezado principal ---
        escribirEfecto("\n----------------------\n", 2);
        escribirEfecto("          LOGIN\n", 2);
        escribirEfecto("----------------------\n", 2);
        escribirEfecto("Ingrese sus datos:\n", 2);

        //================ MAIL ================
        System.out.print("Mail: ");
        String mailL = sc.nextLine();
        mailL = u.validarMail(mailL);
        //======================================

        //================= DNI =================
        long dniL = 0;
        boolean dniValido = false;

        while (!dniValido) {
            System.out.print("DNI: ");
            try {
                dniL = sc.nextLong();
                dniL = u.validarDni(dniL);
                sc.nextLine(); // limpiar buffer
                dniValido = true;
            } catch (InputMismatchException e) {
                escribirEfecto(" Error: el DNI debe ser un número. Intente nuevamente.\n", 10);
                sc.nextLine(); // limpiar entrada incorrecta
            }
        }
        //=============== FIN DNI ===============

        //============= CONTRASEÑA ==============
        System.out.print("Contraseña: ");
        String passwordL = sc.nextLine();
        //============= FIN CONTRASEÑA ==========

        //=========== VALIDACIÓN LOGIN ==========
        for (int i = 0; i < user.size(); i++) {
            Usuarios usuario = user.get(i);

            if (usuario.getMail().equalsIgnoreCase(mailL) &&
            usuario.getDni() == dniL &&
            usuario.getPassword().equals(passwordL)) {

                escribirEfecto(" Login exitoso. Bienvenido, " + usuario.getNombre() + "!\n", 10);
                return usuario; // Devuelve el usuario autenticado
            }
        }
        //=========== FIN VALIDACIÓN ============

        return null;
    }

    /**
     * Registra un nuevo usuario en el sistema bancario.
     *
     * <p>Este método solicita los datos personales del nuevo usuario (nombre, edad, mail, DNI,
     * provincia, localidad, dirección y contraseña), validando cada uno con los métodos
     * correspondientes de la clase {@link Usuarios}. En caso de error en el formato o tipo de dato,
     * el método vuelve a solicitar la información hasta que sea correcta.</p>
     *
     * <ul>
     *   <li>La edad se valida mediante {@link Usuarios#validarEdad(int)}, asegurando que esté dentro del rango permitido.</li>
     *   <li>El correo se valida con {@link Usuarios#validarMail(String)} y además se verifica que no esté ya registrado.</li>
     *   <li>El DNI se valida con {@link Usuarios#validarDni(long)} e incluye manejo de excepciones con {@code try-catch}.</li>
     *   <li>La contraseña se valida con {@link Usuarios#validarPassword(String)} asegurando complejidad mínima.</li>
     * </ul>
     *
     * <p>Una vez validados todos los datos, se genera un ID único para el usuario, se agrega al
     * ArrayList {@code user}, y se muestra un mensaje de confirmación.</p>
     */
    private void registrarse() {
        Scanner sc = new Scanner(System.in);
        Usuarios u = new Usuarios();

        // --- Encabezado principal ---
        escribirEfecto("\n----------------------\n", 2);
        escribirEfecto("         REGISTRARSE\n", 2);
        escribirEfecto("----------------------\n", 2);
        escribirEfecto("Ingrese sus datos:\n", 2);

        //================ NOMBRE ================
        System.out.print("Nombre: ");
        String nombreR = sc.nextLine();
        //========================================

        //================= EDAD =================
        int edadR = 0;
        boolean edadValida = false;

        while (!edadValida) {
            try {
                System.out.print("Edad: ");
                edadR = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                int edadValidada = u.validarEdad(edadR);

                if (edadValidada != -1) {
                    edadR = edadValidada;
                    edadValida = true;
                } else {
                    escribirEfecto("⚠ Por favor, ingrese nuevamente una edad válida.\n", 4);
                }

            } catch (InputMismatchException e) {
                escribirEfecto(" Error: Debe ingresar un número entero.\n", 4);
                sc.nextLine(); // limpiar entrada inválida
            }
        }
        //=============== FIN EDAD ===============

        //================= MAIL =================
        System.out.print("Mail: ");
        String mailR = sc.nextLine();
        mailR = u.validarMail(mailR);

        while (!validarExisteMail(mailR)) {
            escribirEfecto(" Mail en uso. Use uno diferente:\n", 4);
            mailR = sc.nextLine();
            mailR = u.validarMail(mailR);
        }
        //=============== FIN MAIL ===============

        //================= DNI ==================
        long dniR = 0;
        boolean dniValido = false;

        while (!dniValido) {
            System.out.print("DNI: ");
            try {
                dniR = sc.nextLong();
                sc.nextLine(); // limpia buffer

                // Primero validar formato del DNI
                dniR = u.validarDni(dniR);

                // Luego verificar si ya existe en la lista
                if (!validarExisteDni(dniR)) {
                    escribirEfecto(" Este DNI ya está registrado. Ingrese otro.\n", 4);
                    continue; // vuelve a pedir el DNI
                }

                dniValido = true; // DNI correcto y no existente

            } catch (InputMismatchException e) {
                escribirEfecto(" Error: el DNI debe ser un número. Intente nuevamente.\n", 4);
                sc.nextLine();
            }
        }
        //================ FIN DNI ===============

        //=============== PROVINCIA ==============
        System.out.print("Provincia: ");
        String provinciaR = sc.nextLine();
        provinciaR = u.validarProvincia(provinciaR);

        //=============== LOCALIDAD ==============
        System.out.print("Localidad: ");
        String localidadR = sc.nextLine();
        localidadR = u.validarLocalidad(localidadR);

        //=============== DIRECCIÓN ==============
        System.out.print("Dirección: ");
        String direccionR = sc.nextLine();

        //============== CONTRASEÑA ==============
        System.out.print("Contraseña: ");
        String passwordR = sc.nextLine();
        passwordR = u.validarPassword(passwordR);
        //============= FIN CONTRASEÑA ===========

        //========= CREACIÓN Y REGISTRO ==========
        Usuarios nuevoUsuario = new Usuarios(
                nombreR, mailR, edadR, dniR, provinciaR, localidadR, direccionR, passwordR
            );

        escribirEfecto("\n Usuario registrado correctamente.\n", 3);
        escribirEfecto("💳 Su ID (alias) es: " + nuevoUsuario.getID() + "\n", 3);

        user.add(nuevoUsuario);

        escribirEfecto("\n--------------------------------------\n", 2);
        escribirEfecto(" Registro completado con éxito.\n", 2);
        escribirEfecto("--------------------------------------\n\n", 2);
    }

    /**
     * Permite al usuario ingresar dinero en su cuenta.
     *
     * <p>Este método solicita al usuario un monto a ingresar, validando que sea un número positivo.
     * En caso de ingresar un valor no numérico o menor o igual a cero, se vuelve a solicitar la entrada.
     * Una vez validado, el monto se suma al saldo actual del usuario logueado.</p>
     *
     * <ul>
     *   <li>Si no hay una sesión activa, muestra un mensaje de advertencia y finaliza.</li>
     *   <li>Controla errores mediante {@code try-catch} para evitar fallos por entradas no numéricas.</li>
     *   <li>Actualiza el saldo en el objeto {@link Usuarios} del usuario logueado.</li>
     * </ul>
     *
     * <p>Ejemplo de uso:</p>
     * <pre>{@code
     * Banco b = new Banco();
     * b.login();
     * b.ingresarDinero();
     * }</pre>
     */
    private void ingresarDinero() {

        Scanner sc = new Scanner(System.in);
        double cantIngresar = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print("¿Cuánto deseas ingresar? $");
            try {
                cantIngresar = sc.nextDouble();

                if (cantIngresar <= 0) {
                    System.out.println(" Debe ingresar un monto mayor a 0.");
                } else {
                    valido = true; //monto correcto, sale del while
                }

            } catch (InputMismatchException e) {
                // Si el usuario ingresa algo no numérico, vuelve a pedir el valor
                System.out.println(" Entrada inválida. Ingresa un número válido.");
                sc.nextLine(); // limpiar buffer para evitar bucle infinito
            }
        }

        // Actualiza el saldo del usuario actual
        double nuevoSaldo = usuarioActual.getSaldo() + cantIngresar;
        usuarioActual.setSaldo(nuevoSaldo);

        // Mensajes de confirmación
        System.out.println(" Dinero ingresado correctamente.");
        System.out.println(" Tu saldo actualizado es: $" + nuevoSaldo);
    }

    /**
     * Permite al usuario retirar dinero de su cuenta bancaria.
     *
     * <p>El método solicita el monto a retirar, valida que no sea negativo ni superior al saldo disponible
     * y, si es correcto, actualiza el saldo del usuario logueado.</p>
     *
     * <ul>
     *   <li>Si el monto es inválido, solicita una nueva entrada.</li>
     *   <li>Si la entrada no es un número validación con {@code try-catch}.</li>
     *   <li>Actualiza el saldo final y muestra una confirmación visual.</li>
     * </ul>
     */
    private void retirarDinero() {
        Scanner sc = new Scanner(System.in);

        for (Usuarios u : user) {
            if (u.getID() == idLogueado) {

                // --- Encabezado con efecto ---
                escribirEfecto("==============================================\n", 2);
                escribirEfecto("                RETIRO DE DINERO            \n", 2);
                escribirEfecto("==============================================\n\n", 2);

                double saldoRetirado = 0;
                boolean valido = false;

                while (!valido) {
                    try {
                        System.out.print("Ingrese el monto a retirar (Disponible: $" + u.getSaldo() + "): ");
                        saldoRetirado = sc.nextDouble();
                        sc.nextLine(); // limpiar buffer

                        if (saldoRetirado <= 0) {
                            escribirEfecto("⚠ El monto debe ser mayor a $0.\n", 4);
                        } else if (saldoRetirado > u.getSaldo()) {
                            escribirEfecto(" No posee saldo suficiente.\n", 4);
                        } else {
                            valido = true; // monto correcto
                        }

                    } catch (InputMismatchException e) {
                        escribirEfecto(" Error: ingrese solo números válidos (sin letras ni símbolos).\n", 5);
                        sc.nextLine(); // limpiar entrada incorrecta
                    }
                }

                // --- Actualización del saldo ---
                double saldoFinal = u.getSaldo() - saldoRetirado;
                u.setSaldo(saldoFinal);

                // --- Confirmación visual ---
                escribirEfecto("\n Dinero retirado exitosamente! Nuevo saldo: $" 
                    + u.getSaldo() + " #$^@&^@&#$#@!^@#%!@%", 3);
            }
        }
    }

    /**
     * Muestra toda la información de la cuenta del usuario actualmente logueado.
     *
     * <p>El método recorre la lista {@code user} buscando el usuario cuyo ID coincide con
     * el valor almacenado en {@code idLogueado}. Una vez encontrado, imprime en consola
     * todos los datos personales y bancarios del usuario.</p>
     *
     * <ul>
     *   <li>Si el usuario no está logueado, muestra un mensaje de advertencia.</li>
     *   <li>Incluye información detallada como nombre, edad, DNI, mail, provincia, localidad, dirección y saldo.</li>
     * </ul>
     */
    private void informacionCuenta() {
        System.out.println("\n==============================");
        System.out.println(" INFORMACIÓN DE CUENTA");
        System.out.println("==============================");

        // Busca al usuario logueado por su ID
        for (Usuarios u : user) {
            if (u.getID() == idLogueado) {
                // Muestra la información personal y bancaria del usuario
                System.out.println("Nombre: " + u.getNombre());
                System.out.println("Edad: " + u.getEdad());
                System.out.println("Mail: " + u.getMail());
                System.out.println("DNI: " + u.getDni());
                System.out.println("Provincia: " + u.getProvincia());
                System.out.println("Localidad: " + u.getLocalidad());
                System.out.println("Dirección: " + u.getDireccion());
                System.out.println("Saldo actual: $" + u.getSaldo());
                System.out.println("Alias/ID: " + u.getID());
                break;
            }
        }

        System.out.println("==============================\n");
    }

    /**
     * Realiza una transferencia de dinero entre dos cuentas registradas.
     *
     * <p>Busca al emisor y al destinatario según sus IDs, valida el saldo disponible,
     * solicita confirmación y ejecuta la transferencia. Finalmente, registra la operación
     * en el historial del emisor.</p>
     *
     * <ul>
     *   <li>Verifica saldo suficiente antes de continuar.</li>
     *   <li>Solicita confirmación explícita antes de transferir.</li>
     *   <li>Actualiza el saldo del emisor y del destinatario.</li>
     *   <li>Registra fecha, monto, emisor y destinatario en el comprobante.</li>
     * </ul>
     *
     * @param miPIN  ID del usuario emisor (actualmente logueado)
     * @param pinDest ID del usuario destinatario
     */
    private void realizarTransferencia(int miPIN, int pinDest) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        // --- Inicialización ---
        Transferencia t = new Transferencia();
        boolean estadoTransferencia = false;

        escribirEfecto("\n==============================\n", 2);
        escribirEfecto(" REALIZAR TRANSFERENCIA\n", 2);
        escribirEfecto("==============================\n", 2);

        double montoEnviado = 0;

        // --- Buscar y validar usuario emisor ---
        Usuarios emisor = null;
        for (Usuarios u : user) {
            if (u.getID() == miPIN) {
                emisor = u;

                if (u.getSaldo() == 0) {
                    escribirEfecto(" No hay dinero en la cuenta.\n", 5);
                    return;
                }

                boolean montoValido = false;

                while (!montoValido) {
                    escribirEfecto("Ingrese el monto a transferir (Saldo disponible $" + u.getSaldo() + "): ", 5);

                    //Validar que se ingrese un número válido
                    if (!sc.hasNextDouble()) {
                        escribirEfecto(" Entrada inválida. Debe ingresar un número.\n", 5);
                        sc.next(); // limpiar entrada errónea
                        continue;
                    }

                    montoEnviado = sc.nextDouble();
                    t.setMonto(montoEnviado);

                    //Validar límites del monto
                    if (montoEnviado <= 0 || montoEnviado > u.getSaldo()) {
                        escribirEfecto(" Monto inválido. Debe ser mayor a 0 y menor o igual a tu saldo actual ($" + u.getSaldo() + ").\n", 5);
                    } else {
                        montoValido = true;
                    }
                }

                t.setEmisor(u.getNombre());
                sc.nextLine(); // limpiar buffer
            }
        }

        // --- Buscar destinatario ---
        Usuarios destinatario = null;
        for (Usuarios u : user) {
            if (u.getID() == pinDest) {
                destinatario = u;
                t.setDestinatario(u.getNombre());
                break;
            }
        }

        // --- Validar existencia del destinatario ---
        if (destinatario == null) {
            escribirEfecto(" No se encontró una cuenta válida para el ID destinatario ingresado.\n", 5);
            escribirEfecto(" No se realizó la transferencia.\n", 5);
            return;
        }

        // --- Confirmación antes de ejecutar ---
        escribirEfecto("\n⚠ Está a punto de transferir $" + montoEnviado + " a " + destinatario.getNombre() + " (ID: " + destinatario.getID() + ")\n", 3);
        System.out.print("¿Desea continuar? (S/N): ");
        String confirmar = sc.nextLine().trim().toUpperCase();

        if (!confirmar.equals("S")) {
            escribirEfecto(" Transferencia cancelada por el usuario.\n", 5);
            return;
        }

        // --- Actualización de saldos ---
        double nuevoSaldoEmisor = emisor.getSaldo() - montoEnviado;
        emisor.setSaldo(nuevoSaldoEmisor);
        escribirEfecto(" Dinero descontado correctamente. Tu nuevo saldo es: $" + nuevoSaldoEmisor + "\n", 3);

        double nuevoSaldoDest = destinatario.getSaldo() + montoEnviado;
        destinatario.setSaldo(nuevoSaldoDest);
        estadoTransferencia = true;
        t.setFecha(LocalDateTime.now().format(dtf));

        // --- Resultados finales ---
        escribirEfecto("\n💰 Transferencia enviada a: " + destinatario.getNombre() + " (ID: " + destinatario.getID() + ")\n", 3);
        escribirEfecto("Monto transferido: $" + montoEnviado + "\n", 3);
        escribirEfecto("Saldo del destinatario actualizado: $" + nuevoSaldoDest + "\n", 3);

        if (estadoTransferencia) {
            escribirEfecto("\n Transferencia completada con éxito.\n", 4);
        }

        escribirEfecto("=====================================\n\n", 2);

        // --- Registrar transferencia ---
        emisor.addTransfer(t);
    }

    /**
     * Muestra el historial de transferencias del usuario logueado.
     *
     * <p>Este método recorre la lista de transferencias asociada al usuario actual
     * y muestra, de forma ordenada, cada operación realizada con su monto, fecha y destinatario.</p>
     *
     * <ul>
     *   <li>Si el usuario no posee transferencias, muestra un mensaje indicando que no hay registros.</li>
     *   <li>Cada transferencia se muestra numerada y formateada con íconos visuales.</li>
     * </ul>
     */
    private void historialTransferencia() {
        for (Usuarios u : user) {
            if (u.getID() == idLogueado) {

                // --- Encabezado visual ---
                escribirEfecto("=========================================\n", 2);
                escribirEfecto("         HISTORIAL DE TRANSFERENCIAS\n", 2);
                escribirEfecto("=========================================\n\n", 2);

                // --- Validación de registros ---
                if (u.getTransfer().isEmpty()) {
                    escribirEfecto(" No tienes transferencias registradas.\n\n", 3);
                    return;
                }

                // --- Listado de transferencias ---
                for (int i = 0; i < u.getTransfer().size(); i++) {
                    Transferencia t = u.getTransfer().get(i);
                    escribirEfecto("🔹 Transferencia #" + (i + 1) + "\n", 2);
                    System.out.println("    Monto:      $" + t.getMonto());
                    System.out.println("    Fecha:      " + t.getFecha());
                    System.out.println("    Destino:    " + t.getDestinatario());
                    System.out.println("-----------------------------------------");
                }
            }
        }
    }

    /**
     * Elimina la cuenta del usuario actualmente logueado.
     *
     * <p>Este método busca dentro de la lista {@code user} el usuario cuyo ID coincida con 
     * el valor almacenado en {@code idLogueado}. Antes de eliminar la cuenta, 
     * se solicita confirmación al usuario para evitar eliminaciones accidentales.</p>
     *
     * <ul>
     *   <li>Si el usuario confirma, se elimina el registro de la lista y se cierra la sesión.</li>
     *   <li>Si el usuario cancela, no se realiza ninguna acción.</li>
     * </ul>
     *
     * <p>Tras eliminar o cancelar, se muestra la lista de usuarios actualizada.</p>
     */
    private void eliminarCuenta() {
        Scanner sc = new Scanner(System.in);

        // Verifica si hay una sesión activa antes de intentar eliminar
        if (usuarioActual == null || idLogueado == -1) {
            System.out.println("⚠ No hay ninguna cuenta activa para eliminar.");
            return;
        }

        System.out.print("⚠ ¿Está seguro que desea eliminar su cuenta? (S/N): ");
        String confirmacion = sc.nextLine().trim().toUpperCase();

        if (!confirmacion.equals("S")) {
            System.out.println(" Operación cancelada. Su cuenta sigue activa.");
            return;
        }

        // Busca el usuario logueado en la lista y lo elimina
        for (int i = 0; i < user.size(); i++) {
            if (user.get(i).getID() == idLogueado) {
                user.remove(i); // elimina el usuario de la lista
                System.out.println(" Cuenta eliminada correctamente.");

                // Limpia sesión actual
                usuarioActual = null;
                idLogueado = -1;
                break; // salir después de eliminar
            }
        }

        // Muestra la lista actualizada de usuarios
        listarUsuarios();
    }

    //===========================================================================
    //                              METODOS PRIVADOS VALIDACIONES
    //===========================================================================

    /**
     * Verifica que el usuario ingrese un número entero válido dentro de un rango.
     *
     * <p>Este método se utiliza para validar entradas numéricas como opciones de menú
     * o valores de edad, evitando errores por entradas no numéricas o fuera de rango.</p>
     *
     * <ul>
     *   <li>Si el valor ingresado no es un número entero, se muestra un mensaje de error.</li>
     *   <li>Si el número está fuera del rango permitido, se solicita nuevamente la entrada.</li>
     *   <li>El método no retorna hasta obtener un valor válido.</li>
     * </ul>
     *
     * @param texto mensaje que se mostrará al usuario.
     * @param min   valor mínimo permitido.
     * @param max   valor máximo permitido.
     * @return el número entero validado.
     */
    private int verificarNum(String texto, int min, int max) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(texto);

            try {
                num = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                if (num < min || num > max) {
                    escribirEfecto(" Ingrese un número entre " + min + " y " + max + ".\n", 5);
                } else {
                    valido = true;
                }

            } catch (InputMismatchException e) {
                escribirEfecto(" Error: debe ingresar un número entero.\n", 5);
                sc.nextLine(); // limpiar entrada incorrecta
            }
        }

        return num;
    }

    /**
     * Muestra texto con efecto de escritura tipo "máquina de escribir".
     *
     * <p>Este método recorre el texto carácter por carácter, imprimiéndolo con una
     * pequeña pausa configurable entre cada uno. Ideal para efectos visuales en
     * menús, títulos o mensajes importantes.</p>
     *
     * @param texto     el texto a mostrar
     * @param velocidad la velocidad de impresión en milisegundos por carácter
     */
    private static void escribirEfecto(String texto, int velocidad) {
        if (velocidad < 0) velocidad = 0; // evita errores si se pasa un valor negativo

        for (char c : texto.toCharArray()) {
            System.out.print(c);
            try {
                Thread.sleep(velocidad);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // buena práctica: restablecer el hilo
            }
        }
    }

    /**
     * Verifica que el ID ingresado por el usuario exista dentro de la lista {@code user}.
     *
     * <p>Este método garantiza que el ID destino de una transferencia sea válido,
     * es decir, que pertenezca a un usuario existente y que no sea el mismo que
     * el del usuario actualmente logueado. Si no hay otros usuarios registrados,
     * o si ocurre una entrada inválida, el método devuelve {@code -1} para que
     * el flujo principal (por ejemplo, {@code menu2()}) retorne automáticamente.</p>
     *
     * <p>El método utiliza manejo de excepciones mediante {@link InputMismatchException}
     * para evitar que el programa se bloquee ante entradas no numéricas.</p>
     *
     * @param idSeleccionado el ID ingresado inicialmente por el usuario.
     * @return un ID válido de otro usuario, o {@code -1} si no hay destinatarios válidos
     *         o si se produce un error de validación.
     */
    private int validarIdSelect(int idSeleccionado) {
        Scanner sc = new Scanner(System.in);
        boolean idValido = false;

        if (user.size() <= 1) {
            escribirEfecto(" No hay otros usuarios registrados para transferir.\n", 5);
            escribirEfecto(" Regresando al menú principal...\n", 5);
            return -1; // Señal de cancelación
        }

        // Bucle hasta ingresar un ID válido o cancelar manualmente
        while (!idValido) {
            try {
                boolean encontrado = false;

                // Verifica si el ID ingresado pertenece a otro usuario
                for (Usuarios u : user) {
                    if (u.getID() == idSeleccionado && u.getID() != idLogueado) {
                        idValido = true;
                        encontrado = true;
                        break;
                    }
                }

                //Si no se encuentra el ID o es el mismo que el del usuario actual
                if (!encontrado) {
                    escribirEfecto(" ID no válido o pertenece a su propia cuenta.\n", 4);
                    System.out.print(" Ingrese otro ID (o -1 para cancelar): ");
                    idSeleccionado = sc.nextInt();
                    sc.nextLine();

                    // Si ingresa -1, se cancela la validación y vuelve al menú
                    if (idSeleccionado == -1) {
                        escribirEfecto(" Operación cancelada. Regresando al menú principal...\n", 5);
                        return -1;
                    }
                }

            } catch (InputMismatchException e) {
                escribirEfecto("⚠ Error: debe ingresar un número entero válido.\n", 4);
                sc.nextLine(); // limpiar entrada incorrecta
                System.out.print(" Ingrese nuevamente un ID numérico (o -1 para cancelar): ");
                idSeleccionado = -1;
            }
        }

        return idSeleccionado;
    }

    /**
     * Verifica si un correo electrónico ya está registrado en el sistema.
     *
     * <p>Este método recorre la lista {@code user} y compara el correo ingresado con los ya existentes.
     * La comparación se realiza en minúsculas y sin espacios, para evitar duplicados por diferencias de formato.</p>
     *
     * <ul>
     *   <li>Devuelve {@code false} si el correo ya está en uso.</li>
     *   <li>Devuelve {@code true} si el correo no existe en la base de usuarios.</li>
     * </ul>
     *
     * @param mail el correo electrónico ingresado por el usuario
     * @return {@code true} si el correo no está en uso, {@code false} si ya existe o si el valor es {@code null}.
     */
    private boolean validarExisteMail(String mail) {
        // Evita errores por valores nulos
        if (mail == null) return false;

        // Normaliza el formato del correo: quita espacios y convierte a minúsculas
        String mailNormalizado = mail.trim().toLowerCase();

        // Recorre la lista de usuarios y compara los correos existentes
        for (Usuarios u : user) {
            if (u.getMail() != null && u.getMail().trim().toLowerCase().equals(mailNormalizado)) {
                return false; //El mail ya está en uso
            }
        }

        return true; //El mail no existe, puede registrarse
    }

    /**
     * Verifica si un DNI ya está registrado en el sistema.
     *
     * <p>Este método recorre la lista {@code user} y compara el número de DNI ingresado con los ya registrados.
     * Si encuentra coincidencia, devuelve {@code false} para indicar que el DNI está en uso.</p>
     *
     * <ul>
     *   <li>Devuelve {@code false} si el DNI ya está registrado.</li>
     *   <li>Devuelve {@code true} si el DNI no existe en el sistema.</li>
     * </ul>
     *
     * @param dni el número de DNI a validar
     * @return {@code true} si el DNI no existe, {@code false} si ya está registrado.
     */
    private boolean validarExisteDni(long dni) {
        // Recorre la lista de usuarios registrados
        for (Usuarios u : user) {
            if (dni == u.getDni()) {
                return false; //El DNI ya está en uso
            }
        }

        return true; //DNI válido (no existente)
    }

    /**
     * Muestra en consola la lista completa de usuarios registrados.
     *
     * <p>Este método recorre el ArrayList {@code user} y muestra los datos básicos de cada usuario:
     * ID, nombre, mail y DNI. Excluye de la lista al usuario que está actualmente logueado,
     * para evitar mostrar su propia información.</p>
     * 
     * 
     */
    private void listarUsuarios() {
        System.out.println("\n--- Lista de usuarios registrados ---\n");

        // Recorre todos los usuarios registrados
        for (Usuarios u : user) {
            // Evita mostrar al usuario que esta actualmente logueado
            if (u.getID() != idLogueado) {
                System.out.println("------------------------");
                System.out.println("ID: " + u.getID());
                System.out.println("Nombre: " + u.getNombre());
                System.out.println("DNI: " + u.getDni());
                System.out.println("------------------------");
            }
        }
    }

}