/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Parcial3;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author rafhi
 */
public class ConexionMySQL {
   public String db="TercerParcial";
   public String url="jdbc:mysql://localhost:3306/"+db;
   public String usuario="root";
   public String pass="12345";
   
   public ConexionMySQL(){
       
   }
   public Connection Conectar(){
       Connection enlace=null;
       try{
           Class.forName("com.mysql.cj.jdbc.Driver");
           enlace=(Connection)DriverManager.getConnection(this.url,this.usuario,this.pass);
       }catch(Exception e){
           JOptionPane.showMessageDialog(null,e);
       }
       return enlace;
   }
}
