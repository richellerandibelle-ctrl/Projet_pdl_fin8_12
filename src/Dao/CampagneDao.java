package Dao;
 
import java.sql.*;
import java.sql.Connection;          // Pour la connexion
import java.sql.PreparedStatement;    // Pour tes requêtes
import java.sql.ResultSet;           // Pour lire les résultats
import java.sql.SQLException;        // Pour gérer les erreurs
import java.util.ArrayList;          // Pour ta liste d'étudiants
import java.util.List;               // Pour l'interface List
import Pack1.Campagne;
 
public class CampagneDao extends ConnectionDAO {
 
	public int ajouter(Campagne c) {
		   Connection con = null;
		   PreparedStatement ps = null;
		   int result = 0;
		   try {
		       con = getConnection();
		       String sql = "INSERT INTO CAMPAGNE (ID_CAMPAGNE, DATE_DEBUT, DATE_FIN, NOMBRE_CHOIX_MAX) VALUES (?, ?, ?, ?)";
		       ps = con.prepareStatement(sql);
		       ps.setInt(1, c.getIdCampagne());
		       ps.setString(2, c.getDateDebut());
		       ps.setString(3, c.getDateFin());
		       ps.setInt(4, c.getNbreChoixMax());
		       result = ps.executeUpdate();
		   } catch (SQLException e) {
		       e.printStackTrace();
		   } finally {
		       try {
		           if (ps != null) ps.close();
		           if (con != null) con.close();
		       } catch (SQLException e) {}
		   }
		   return result;
		}
		public List<Campagne> lister() {
		   List<Campagne> liste = new ArrayList<>();
		   Connection con = null;
		   PreparedStatement ps = null;
		   ResultSet rs = null;
		   try {
		       con = getConnection();
		       String sql = "SELECT * FROM CAMPAGNE";
		       ps = con.prepareStatement(sql);
		       rs = ps.executeQuery();
		       while (rs.next()) {
		           Campagne c = new Campagne(
		               rs.getInt("IDCAMPAGNE"),
		               rs.getString("DATEDEBUT"),
		               rs.getString("DATEFIN"),
		               rs.getInt("NOMBRECHOIXMAX")
		           );
		           liste.add(c);
		       }
		   } catch (SQLException e) {
		       e.printStackTrace();
		   } finally {
		       try {
		           if (rs != null) rs.close();
		           if (ps != null) ps.close();
		           if (con != null) con.close();
		       } catch (SQLException e) {}
		   }
		   return liste;
		}
		public int modifier(Campagne c) {
		   Connection con = null;
		   PreparedStatement ps = null;
		   int result = 0;
		   try {
		       con = getConnection();
		       String sql = "UPDATE CAMPAGNE SET NOM_CAMPAGNE=?, DATE_DEBUT=?, DATE_FIN=? WHERE ID_CAMPAGNE=?";
		       ps = con.prepareStatement(sql);
		       ps.setInt(1, c.getIdCampagne());
		       ps.setString(2, c.getDateDebut());
		       ps.setString(3, c.getDateFin());
		       ps.setInt(4, c.getNbreChoixMax());
 
		       result = ps.executeUpdate();
		   } catch (SQLException e) {
		       e.printStackTrace();
		   } finally {
		       try {
		           if (ps != null) ps.close();
		           if (con != null) con.close();
		       } catch (SQLException e) {}
		   }
		   return result;
		}
		public int supprimer(int id) {
		   Connection con = null;
		   PreparedStatement ps = null;
		   int result = 0;
		   try {
		       con = getConnection();
		       String sql = "DELETE FROM CAMPAGNE WHERE ID_CAMPAGNE = ?";
		       ps = con.prepareStatement(sql);
		       ps.setInt(1, id);
		       result = ps.executeUpdate();
		   } catch (SQLException e) {
		       e.printStackTrace();
		   } finally {
		       try {
		           if (ps != null) ps.close();
		           if (con != null) con.close();
		       } catch (SQLException e) {}
		   }
		   return result;
		}
	
	
}
 
