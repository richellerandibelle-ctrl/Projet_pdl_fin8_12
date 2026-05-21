package Dao;

import java.sql.*;
import java.sql.Connection;          // Pour la connexion
import java.sql.PreparedStatement;    // Pour tes requêtes
import java.sql.ResultSet;           // Pour lire les résultats
import java.sql.SQLException;        // Pour gérer les erreurs
import java.util.ArrayList;          // Pour ta liste d'étudiants
import java.util.List;               // Pour l'interface List

import Pack1.Admin;

	public class AdminDao extends ConnectionDAO {

	    /**
	     * AJOUTER un étudiant (CREATE)
	     * Utilise l'email comme identifiant unique
	     */
	    public int ajouter(Admin adm) {
	        Connection con = null;
	        PreparedStatement ps = null;
	        int resultat = 0;

	        try {
	            // On utilise la méthode de ta classe ConnectionDAO
	            con = getConnection(); 
	            
	            // Requête SQL adaptée à tes 3 colonnes
	            String sql = "INSERT INTO ADMIN (EMAILADMIN, MDP, FONCTIONADMIN) VALUES (?, ?, ?)";
	            
	            ps = con.prepareStatement(sql);
	            ps.setString(1, adm.getEmail());
	            ps.setString(2, adm.getMdp());
	            ps.setString(3, adm.getFonction());
	            
	            resultat = ps.executeUpdate();
	            
	        } catch (SQLException e) {
	            System.err.println("Erreur lors de l'ajout : " + e.getMessage());
	        } finally {
	            try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
	        }
	        return resultat;
	    }
	    
	    public boolean verifierConnexionAdmin(String email, String mdp) {
	        Connection con = null;
	        PreparedStatement ps = null;
	        try {
	            con = getConnection();
	            String sql = "SELECT * FROM ADMIN WHERE EMAILADMIN = ? AND MDP = ?";
	            ps = con.prepareStatement(sql);
	            ps.setString(1, email);
	            ps.setString(2, mdp);
	            ResultSet rs = ps.executeQuery();
	            return rs.next();
	        } catch (SQLException e) {
	            System.err.println("Erreur connexion : " + e.getMessage());
	            return false;
	        } finally {
	            try {
	                if (ps != null) ps.close();
	                if (con != null) con.close();
	            } catch (SQLException e) {}
	        }
	    }

	    /**
	     * RÉCUPÉRER tous les étudiants (READ)
	     */
	    public List<Admin> lister() {
	        List<Admin> liste = new ArrayList<>();
	        Connection con = null;
	        PreparedStatement ps = null;
	        ResultSet rs = null;

	        try {
	            con = getConnection();
	            String sql = "SELECT * FROM ADMIN";
	            ps = con.prepareStatement(sql);
	            rs = ps.executeQuery();

	            while (rs.next()) {
	                // On crée l'objet. Note : j'ai mis 0 pour l'idUser car tu as dit qu'il n'y en a pas
	                Admin adm = new Admin(
	                    rs.getString("EMAILADMIN"),
	                    rs.getString("MDP"),
	                    rs.getString("FONCTIONADMIN")
	                );
	                liste.add(adm);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        } finally {
	            try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
	        }
	        return liste;
	    }
	    public int supprimerTous() {
	    	   Connection con = null;
	    	   PreparedStatement ps = null;
	    	   int result = 0;
	    	   try {
	    	       con = getConnection();
	    	       String sql = "DELETE FROM ADMIN";
	    	       ps = con.prepareStatement(sql);
	    	       result = ps.executeUpdate();
	    	   } catch (SQLException e) {
	    	       e.printStackTrace();
	    	   } finally {
	    	       try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
	    	   }
	    	   return result;
	    	}

}
