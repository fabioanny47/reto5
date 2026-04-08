
package model;

public class Pelicula {
    private String titulo;
    private String resumen;
    private int    ano;
    private String nombredirector;
    
  
    public String getTitulo() {
        return titulo;
    }

  
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

   
    public String getResumen() {
        return resumen;
    }

  
    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

   
    public int getAno() {
        return ano;
        
    }
   
    public void setAno(int ano) {
        this.ano = ano;
    }

    
    public String getNombredirector() {
        return nombredirector;
    }

    public void setNombreDirector(String nombreDirector){
        this.nombredirector = nombreDirector;
    }
    
 


}   


