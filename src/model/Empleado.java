package model;

/**
 * Representa a un empleado de la agencia Llanquihue Tour.
 * Hereda los datos generales de Persona y agrega información laboral.
 */
public class Empleado extends Persona {
    private String cargo;
    private int sueldo;

    /**
     * Constructor que inicializa los datos del empleado.
     * @param nombre nombre completo del empleado
     * @param email correo electrónico de contacto
     * @param telefono número de teléfono
     * @param direccion dirección asociada al empleado
     * @param cargo cargo que desempeña en la agencia
     * @param sueldo sueldo mensual del empleado
     */
    public Empleado(String nombre, String email, String telefono, Direccion direccion, String cargo, int sueldo) {
        super(nombre, email, telefono, direccion);
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    /**
    *Getters y Setters para acceder y modificar los atributos del empleado
    */

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public int getSueldo() {
        return sueldo;
    }

    public void setSueldo(int sueldo) {
        this.sueldo = sueldo;
    }

    /**
     * Retorna una representación legible del empleado con todos sus datos.
     * Reutiliza el toString() de Persona mediante super.toString().
     * @return string con los datos del empleado formateados
     */
    @Override
    public String toString() {
        return "Datos de empleado:" +
                "\n  " + super.toString() +
                "\n  Cargo: " + cargo +
                "\n  Sueldo: " + sueldo;
    }
}