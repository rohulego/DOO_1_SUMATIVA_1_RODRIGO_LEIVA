
package model;

public class Edad {
    
    private int edad;

    public Edad() {
    }

    public Edad(int edadValidada) {
        
        if (edadValidada <= 0) {
            throw new IllegalArgumentException("La edad debe ser un número mayor a 0");
        }
        this.edad = edadValidada;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "" + edad;
    }    
}
