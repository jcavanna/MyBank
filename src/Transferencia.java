

/**
 * ============================================================
 * C L A S E   T R A N S F E R E N C I A
 * ============================================================
 *
 * Descripción general:
 * --------------------
 * Representa una transacción monetaria entre dos usuarios dentro del sistema
 * bancario ICBC Argentina. 
 *
 * Cada transferencia registra información como fecha, monto, emisor,
 * destinatario, estado y un identificador único. 
 *
 * También permite la generación de comprobantes y registro de operaciones
 * en el historial de los usuarios.
 *
 * ============================================================
 * @author  Corti - Cavanna
 * @version 1.0
 * @date    26/10/2025
 * @since   2025
 * ============================================================
 * Clase que modela una transferencia bancaria entre dos usuarios.
 * Contiene datos esenciales de la operación: fecha, monto, emisor,
 * destinatario y estado.
 */
public class Transferencia {

    // ============================
    //   ATRIBUTOS PRINCIPALES
    // ============================

    private String fecha;
    private double monto;
    private int id;
    private String destinatario;
    private String emisor;
    private boolean estado;


    // ============================
    //   CONSTRUCTOR
    // ============================

    /**
     * Constructor por defecto.
     * Inicializa un objeto vacío de tipo {@code Transferencia}.
     * Los valores deben ser seteados posteriormente mediante los setters.
     */
    public Transferencia() {}

    // ============================
    //   GETTERS Y SETTERS
    // ============================

    /** @return la fecha de la transferencia. */
    public String getFecha() { return fecha; }

    /** @param fecha la fecha y hora de la transferencia. */
    public void setFecha(String fecha) { this.fecha = fecha; }

    /** @return el monto transferido. */
    public double getMonto() { return monto; }

    /** @param monto el monto de dinero transferido. */
    public void setMonto(double monto) { this.monto = monto; }

    /** @return el identificador único de la transferencia. */
    public int getId() { return id; }

    /** @param id el identificador único asignado a la transferencia. */
    public void setId(int id) { this.id = id; }

    /** @return el nombre del destinatario de la transferencia. */
    public String getDestinatario() { return this.destinatario; }

    /** @param destinatario el nombre del usuario que recibe el dinero. */
    public void setDestinatario(String destinatario) { this.destinatario = destinatario; }

    /** @return el nombre del emisor que envía el dinero. */
    public String getEmisor() { return this.emisor; }

    /** @param emisor el nombre del usuario que realiza la transferencia. */
    public void setEmisor(String emisor) { this.emisor = emisor; }

    /** @return el estado de la transferencia (true si fue exitosa). */
    public boolean isEstado() { return estado; }

    /** @param estado define si la transferencia fue completada exitosamente. */
    public void setEstado(boolean estado) { this.estado = estado; }
}
