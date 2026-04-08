
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;



public class Dao extends conexionDb {
    
       
    public List listar(){
        List <Pelicula> datos = new ArrayList<>();
        PreparedStatement statementListar;
        ResultSet resultSet;
        Connection con = getConnection();        
        String sql= "SELECT * FROM peliculas";
        try{
            statementListar=con.prepareStatement(sql);
            resultSet=statementListar.executeQuery();
            
            while(resultSet.next()){
                Pelicula nuevaPelicula = new Pelicula();
                nuevaPelicula.setTitulo(resultSet.getString(1));
                nuevaPelicula.setResumen(resultSet.getString(2));
                nuevaPelicula.setAno(resultSet.getInt(3));
                nuevaPelicula.setNombreDirector(resultSet.getString(4));
                datos.add(nuevaPelicula);
            } 
            
        }catch(Exception e){
            e.printStackTrace();
        }
         return datos;
    }
    
    
    
    public boolean registrar(Pelicula modPelicula){
        PreparedStatement statementGuardar;
        Connection con= getConnection();
        String sql = "INSERT INTO peliculas (titulo , resumen , ano , n_director) "
                + "VALUES (?,?,?,?)";
        try{
            statementGuardar = con.prepareStatement(sql);
            statementGuardar.setString(1 , modPelicula.getTitulo());
            statementGuardar.setString(2 , modPelicula.getResumen());
            statementGuardar.setInt(3 , modPelicula.getAno());
            statementGuardar.setString(4 , modPelicula.getNombredirector());
            statementGuardar.execute();
            
            
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    
    }
    
    
    public List<Pelicula> buscar(String busqueda){
        List<Pelicula> datos = new ArrayList<>();
        PreparedStatement statementBusqPelicula;
        ResultSet resultSet;
        Connection conexion = getConnection();        
        String sql = "SELECT * FROM peliculas WHERE titulo LIKE ? ";
        try{
            statementBusqPelicula = conexion.prepareStatement(sql);
            statementBusqPelicula.setString(1,"%"+ busqueda + "%");
            resultSet = statementBusqPelicula.executeQuery();
            
            while(resultSet.next()){
                Pelicula nuevaPelicula = new Pelicula();
                nuevaPelicula.setTitulo(resultSet.getString(1));
                nuevaPelicula.setResumen(resultSet.getString(2));
                nuevaPelicula.setAno(resultSet.getInt(3));
                nuevaPelicula.setNombreDirector(resultSet.getString(4));
                datos.add(nuevaPelicula);
            } 
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return datos;
     }
    
    public boolean eliminarPelicula(Pelicula tituloPelicula){
        PreparedStatement statementelimPelicula;
        ResultSet resultSet;
        Connection conexion = getConnection(); 
        String sql = "DELETE FROM peliculas WHERE titulo = ? ";
     
        try{
            statementelimPelicula = conexion.prepareStatement(sql);
            statementelimPelicula.setString(1,tituloPelicula.getTitulo());
            statementelimPelicula.execute();
            
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }return false;
   }
    
    public boolean actualizarDatos(Pelicula modpelicula , String editar){
          PreparedStatement statementelimPelicula;
        ResultSet resultSet;
        Connection conexion = getConnection(); 
        String sql = " UPDATE peliculas SET titulo = ? , resumen = ? , ano = ? , n_director = ?  WHERE titulo = ? ";
     
        try{
            statementelimPelicula = conexion.prepareStatement(sql);
            statementelimPelicula.setString(1,modpelicula.getTitulo());
            statementelimPelicula.setString(2,modpelicula.getResumen());
            statementelimPelicula.setInt   (3,modpelicula.getAno());
            statementelimPelicula.setString(4,modpelicula.getNombredirector());
            statementelimPelicula.setString(5,editar);
            statementelimPelicula.execute();
            
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }return false;
        
    }

}