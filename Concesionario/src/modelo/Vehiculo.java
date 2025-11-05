
package modelo;

/**
 *
 * @author Duoc
 */
public class Vehiculo {
    private int precio;
    private String patente, marca;
    private char tipo;
    private int puertas;

    public Vehiculo() {
    }

    public Vehiculo(int precio, String patente, String marca, char tipo, int puertas) {
        this.precio = precio;
        this.patente = patente;
        this.marca = marca;
        this.tipo = tipo;
        this.puertas = puertas;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public char getTipo() {
        return tipo;
    }

    public void setTipo(char tipo) {
        this.tipo = tipo;
    }

    public int getPuertas() {
        return puertas;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "precio=" + precio + ", patente=" + patente + ", marca=" + marca + ", tipo=" + tipo + ", puertas=" + puertas + '}';
    }
    
    
    
}
