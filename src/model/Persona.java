
package model;


public class Persona {
    
    private String nombre;
    private Edad edad;
    private Rut rut;
    private Direccion direccion;

    public Persona() {
    }

    public Persona(String nombre, int edad, String rut, String calle, String ciudad, String region) {
        this.nombre = nombre;
        this.edad = new Edad(edad);
        this.rut = new Rut (rut);
        this.direccion = new Direccion (calle, ciudad, region);
    }

    public String getNombre() {
        return nombre;
    }

    public Edad getEdad() {
        return edad;
    }

    public Rut getRut() {
        return rut;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(Edad edad) {
        this.edad = edad;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
    
    

    @Override
    public String toString() {
        return  "nombre: " + nombre + "\n" + 
                "Edad: " + edad + "\n" + 
                "Rut: " + rut + "\n" + 
                "Dirección: \n" + direccion;
    }
    
    
    
    
    
}

