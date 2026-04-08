
package main;

import model.Dao;
import controller.control;
import java.awt.event.MouseEvent;
import model.Pelicula;
import view.agregar;
import view.consultar;
import view.eliminar;
import view.editar;

public class main {
    public static void main(String [] args){
        Pelicula modPro= new Pelicula();
        Dao modCts = new Dao();
        consultar viewPro= new consultar();
        agregar agregar = new agregar();
        eliminar pagEliminar = new eliminar();
        MouseEvent evt = null ;
        editar pagEditar = new editar();
        
        control control= new control(modCts , viewPro , modPro , agregar , evt , pagEditar , pagEliminar);
        control.iniciar();
        viewPro.setVisible(true);
    
    
    }
    
}
