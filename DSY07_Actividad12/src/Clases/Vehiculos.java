package Clases;

public class Vehiculos {

    private int precio;
    private String marca;
    private String patente;
    private char tipo;
    private int puertas;

    public Vehiculos() {
    }

    public Vehiculos(int precio, String marca, String patente, char tipo, int puertas) {
        this.precio = precio;
        this.marca = marca;
        this.patente = patente;
        this.tipo = tipo;
        this.puertas = puertas;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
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
        return "Vehiculos{" + "precio=" + precio + ", marca=" + marca + ", patente=" + patente + ", tipo=" + tipo + ", puertas=" + puertas + '}';
    }
}
