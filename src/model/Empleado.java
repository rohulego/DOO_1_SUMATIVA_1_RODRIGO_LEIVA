
package model;


public class Empleado extends Persona {
    
    private String cargo;

    public Empleado(String cargo) {
        this.cargo = cargo;
    }

    public Empleado(String cargo, String nombre, int edad, String rut, String calle, String ciudad, String region) {
        super(nombre, edad, rut, calle, ciudad, region);
        this.cargo = cargo;
    }

    public Empleado() {
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }   
    
    @Override
    public String toString() {
        return "Empleado: " + cargo + "\n" + super.toString();
    }
    
    
    
}
