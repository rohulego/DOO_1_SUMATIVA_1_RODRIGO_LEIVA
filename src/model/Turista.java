
package model;


public class Turista extends Persona {
    
    private String ruta;
    private boolean tipoServicio;

    public Turista(){
    
    }
    
    
    public Turista(String ruta, boolean tipoServicio) {
        this.ruta = ruta;
        this.tipoServicio = tipoServicio;
    }

    public Turista(String ruta, boolean tipoServicio, String nombre, int edad, String rut, String calle, String ciudad, String region) {
        super(nombre, edad, rut, calle, ciudad, region);
        this.ruta = ruta;
        this.tipoServicio = tipoServicio;
    }
    
    
    
  

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public boolean isTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(boolean tipoServicio) {
        this.tipoServicio = tipoServicio;
    }
    
    public String obtenerTipoServicio(){
    
        if(tipoServicio){
            return "Servicio Completo";
        }else {
            return "Servicio Simple";
        }
    }

    @Override
    public String toString() {
        return  super.toString() + "\nRuta: " + ruta + "\n" + 
                "Tipo de Servicio: " + obtenerTipoServicio();
            
    }
    
    
    
    
    
}
