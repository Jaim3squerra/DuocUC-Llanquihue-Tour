package model;

/**
 * Representa a una persona vinculada a la agencia Llanquihue Tour,
 * incluyendo sus datos de contacto y dirección.
 */
public class Persona {
    private String nombre;
    private String email;
    private String telefono;
    private Direccion direccion;

    /**
     * Constructor que inicializa todos los datos de la persona.
     * @param nombre nombre completo de la persona
     * @param email correo electrónico de contacto
     * @param telefono número de teléfono
     * @param direccion dirección asociada a la persona
     */
    public Persona(String nombre, String email, String telefono, Direccion direccion) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    /**
    *Getters y Setters para acceder y modificar los atributos de la persona
    */

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    /**
     * Retorna una representación legible de la persona con sus datos de contacto.
     * @return string con los datos de la persona formateados
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre +
                "\n  Email: " + email +
                "\n  Teléfono: " + telefono +
                "\n  " + direccion;
    }
}