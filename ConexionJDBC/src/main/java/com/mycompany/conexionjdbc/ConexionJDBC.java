/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.conexionjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author daya
 */
public class ConexionJDBC {
    
    private static final String URL = "jdbc:mysql://localhost:3306/MyDataBase";
    private static final String USER = "root";
    private static final String PASS = "Duvalin16";
    
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL,USER,PASS);
    }
    //Crear tabla clientes
    public static void crearTabla() throws SQLException{
        String sql = "CREATE TABLE IF NOT EXISTS clientes ("
                + "id INT AUTO_INCREMENT PRIMARY KEY,"
                +"nombre VARCHAR(100),"
                +"password VARCHAR(100))";
        
        try (Connection con = getConnection(); Statement st = con.createStatement()){
            st.execute(sql);
            System.out.println("Tabla creada");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    
    //Metodo obtener clientes 
    public static void obtenerClientes() throws SQLException{
        try(
            Connection con = getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs =stmt.executeQuery("SELECT id, nombre FROM clientes"))
        {
           while(rs.next()){
               int id = rs.getInt("id");
               String nombre = rs.getString("nombre");
               
               System.out.println(id+"|"+nombre);
           } 
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        
    }
    
    //Login seguro con PreparedStatement
        public static boolean loginSeguro(String nombre, String password) throws SQLException{
            String sql = "SELECT * FROM clientes WHERE nombre=? AND password=?";
            try (Connection con = getConnection();
                PreparedStatement ps = con.prepareStatement(sql)){
                ps.setString(1, nombre);
                ps.setString(2, password);
                
                try(ResultSet rs = ps.executeQuery()){
                    return rs.next();
                }
            }catch(SQLException e){
                e.printStackTrace();
                return false;
            }
        }
        
    //Insertar clientes
        public static void insertar (String nombre, String password) throws SQLException{
            String sql = "INSERT INTO clientes (nombre,password) VALUES (?,?)";
            try(
                Connection con = getConnection();
                PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
                    ){
                ps.setString(1, nombre);
                ps.setString(2, password);
                
                int filas = ps.executeUpdate();
                
                if(filas>0){
                    try(ResultSet rs = ps.getGeneratedKeys()){
                        while (rs.next()){
                            System.out.println("Insertado cliente con ID: "+ rs.getInt(1));
                        }
                    }
                }
                }catch (SQLException e){
                    e.printStackTrace();
                }
        }
        
        //Leer clientes por ID
        public static void obtenerClientePorId(int id) throws SQLException{
         String sql = "SELECT id, nombre, password FROM clientes WHERE id = 1";
         try (Connection con = getConnection();
                PreparedStatement ps = con.prepareStatement(sql)){
             ps.setInt(1,id);
             
             try(ResultSet rs = ps.executeQuery()){
                 if(rs.next()){
                     System.out.println("ID:"+ rs.getInt("id")
                     +",Nombre: "+ rs.getString("nombre")
                     +",Password: "+ rs.getString("password"));
                 }else{
                     System.out.println("No se encontro el cliente con ID: "+id);
                 }
         }
        }catch(SQLException e){
            e.printStackTrace();
        }
        }
        
        //Actualizar cliente
        public static void actualizar(int id, String nuevoNombre, String nuevoPassword) throws SQLException{
            String sql = "UPDATE clientes SET nombre= ?, password= ? WHERE id=?";
            
            try(Connection con = getConnection(); PreparedStatement ps= con.prepareStatement(sql)){
                ps.setString(1,nuevoNombre);
                ps.setString(2,nuevoPassword);
                ps.setInt(3, id);
                
                int filas = ps.executeUpdate();
                
                if(filas>0){
                    System.out.println("Cliente actualizado con ID: "+id);
                }else{
                    System.out.println("No se encontro cliente con ID: "+id);
                    
                }
            }catch (SQLException e){
                e.printStackTrace();
            }
            
        }
        
        //Eliminar cliente
        public static void eliminar (int id) throws SQLException{
            String sql = "DELETE FROM clientes WHERE id= ?";
            try(Connection con = getConnection(); PreparedStatement ps= con.prepareStatement(sql)){
                
                ps.setInt(1,id);
                
                int filas = ps.executeUpdate();
                if(filas>0){
                    System.out.println("Cliente eliminado con ID: "+id);
                }else{
                    System.out.println("No se encontro cliente con ID: "+id);
                }
            }catch(SQLException e){
                e.printStackTrace();
            }
        }
    public static void main(String[] args) {
         try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/MyDataBase", "root", "Duvalin16")){
            System.out.println("si se conecto");
    }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
    }

