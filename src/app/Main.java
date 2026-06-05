
package app;

import model.*;

public class Main {
    
    public static void main(String[] args){
    
        try{
        
            //Empleado 1: guía turistico
            Edad edad1 = new Edad();
            edad1.setEdad(35);
                        
            Rut rut1 = new Rut();
            rut1.setNumero("11222333-4");
            
            Direccion direccion1 = new Direccion();
            direccion1.setCalle("Calle Falsa 123");
            direccion1.setCiudad("Puerto Montt");
            direccion1.setRegion("Los Lagos");
                    
            Empleado empleado1 = new Empleado();
            empleado1.setCargo("Guía Turistica");
            empleado1.setNombre("Lilian Jiménez");
            empleado1.setEdad(edad1);
            empleado1.setRut(rut1);
            empleado1.setDireccion(direccion1); 
            
            //Empleado 2: secretario
            Empleado empleado2 = new Empleado("Secretario", "Rodrigo Leiva", 37, "55666777-8", "Av. Yo No Fuí 1313", "Puerto Varas", "Los Lagos");
            
            //Turista 1
            Edad t1Edad = new Edad (56);
           
            Rut t1Rut = new Rut ("12345678-9");
                        
            Direccion t1Direc = new Direccion ("Pasaje 11 953", "Arica", "Arica y Parinacota" );
                        
            Turista turista1 = new Turista();
            turista1.setRuta("Ruta de la montaña");
            turista1.setTipoServicio(true);
            turista1.setNombre("Harold Leiva");
            turista1.setEdad(t1Edad);
            turista1.setRut(t1Rut);
            turista1.setDireccion(t1Direc);
            
            //Turista 2
            Turista turista2 = new Turista ("Ruta del lago",false,"Asmodeo", 66, "69696969-6", "Av. de las Llamas", "Coquimbo", "Coquimbo");
            
                        
            System.out.println("***Llanquihue Tour***\n");
            System.out.println("--- Lista de Empleados ---");
            System.out.println(empleado1);
            System.out.println("----------------------");
            System.out.println(empleado2);
            System.out.println("\n--- Lista de Turistas ---");
            System.out.println(turista1);
            System.out.println("----------------------");
            System.out.println(turista2);
            
        }catch(IllegalArgumentException e){
            System.out.println("Error al ingresar datos: " + e.getMessage());
        }
    
    
    
    }
    
}
