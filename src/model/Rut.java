
package model;

public class Rut {
    
    //ATRIBUTO
    private String numero;

    public Rut() {
    }

    public Rut(String rutValidado) {
        
        if(!rutValidado.matches("[0-9]+-[0-9kK]")){
            throw new IllegalArgumentException("Formato de Rut no Válido");
        }
        this.numero = rutValidado;
    }

    public String getNumero() {
        return numero;
        
        
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return numero;
    }
}
