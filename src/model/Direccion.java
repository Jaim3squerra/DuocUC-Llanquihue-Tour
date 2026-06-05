package model;

/**
 * Representa una dirección específica con la región, comuna, calle y número,
 * para que sea una dirección detallada.
 */
public class Direccion {
    private String region;
    private String comuna;
    private String calle;
    private String numero;

    /**
     * Constructor que inicializa todos los datos de la dirección.
     * @param region región donde se ubica la dirección
     * @param comuna comuna de la dirección
     * @param calle nombre de la calle
     * @param numero número de la dirección
     */
    public Direccion(String region, String comuna, String calle, String numero) {
        this.region = region;
        this.comuna = comuna;
        this.calle = calle;
        this.numero = numero;
    }

    /**
     * Getters y Setters para acceder y modificar los atributos de la dirección
     */
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    /**
     * Retorna una representación legible de la dirección.
     * @return string con la dirección formateada
     */
    @Override
    public String toString() {
        return "Dirección: " + calle +
                " " + numero +
                ", " + comuna +
                ", " + region;
    }
}