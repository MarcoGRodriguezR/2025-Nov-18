package infonavit;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Infonavit {

    public static void main(String[] args) {
        InicioBaseDeDatos();
        
        menu menu = new menu();
        menu.setVisible(true);
    }
    
    public static void InicioBaseDeDatos(){
        String url = "jdbc:mysql://localhost:3306/infonavit",
                usuario = "root",
                contraseña = "";
        
        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña)){
            System.out.println("\n- - > Inicio de coleccion de secciones \n");
            // Un query es una consulta
            String query = "show tables";


            try (PreparedStatement stmt = conn.prepareStatement(query)){
                ResultSet rs = stmt.executeQuery();

                while (rs.next()){
                    String seccion = rs.getString(1);
                    System.out.println(seccion);
                }
            } catch (SQLException e){
                System.out.println("Error al ejectutar la consulta: \n" + e.getMessage());
                return;
            }
            
            System.out.println("\n- - > Fin de coleccion de secciones \n");
        }
        catch (SQLException e){
            System.out.println("Error al acceder la base de datos \n" + e);
        }
    }
}
