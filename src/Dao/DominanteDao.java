package Dao;

import java.sql.*;
import java.sql.Connection;          // Pour la connexion
import java.sql.PreparedStatement;    // Pour tes requêtes
import java.sql.ResultSet;           // Pour lire les résultats
import java.sql.SQLException;        // Pour gérer les erreurs
import java.util.ArrayList;          // Pour ta liste d'étudiants
import java.util.List;               // Pour l'interface List
import Pack1.Dominante;

public class DominanteDao extends ConnectionDAO {

	/**
	 * AJOUTER une dominante (CREATE)
	 * non - Utilise l'email comme identifiant unique
	 */
	public int ajouter(Dominante dom) {
		Connection con = null;
		PreparedStatement ps = null;
		int resultat = 0;

		try {
			// On utilise la méthode de ta classe ConnectionDAO
			con = getConnection();
			// Requête SQL adaptée à tes 3 colonnes
			String sql = "INSERT INTO DOMINANTE (IDDOMINANTE, NOMDOMINANTE, DESCRIPTIONDOMINANTE) VALUES (?, ?, ?)";
			ps = con.prepareStatement(sql);
			ps.setInt(1, dom.getIdDom());
			ps.setString(2, dom.getNomDom());
			ps.setString(3, dom.getDescriptionDom());
			resultat = ps.executeUpdate();
		} catch (SQLException e) {
			System.err.println("Erreur lors de l'ajout : " + e.getMessage());
		} finally {
			try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
		}
		return resultat;
	}

	/**
	 * RÉCUPÉRER toutes les dominantes (READ)
	 */
	public List<Dominante> lister() {
		List<Dominante> liste = new ArrayList<>();
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			con = getConnection();
			String sql = "SELECT * FROM DOMINANTE";
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) {
				// On crée l'objet. Note : j'ai mis 0 pour l'idUser car tu as dit qu'il n'y en a pas
				Dominante dom = new Dominante(
						rs.getInt("IDDOMINANTE"),
						rs.getString("NOMDOMINANTE"),
						rs.getString("DESCRIPTIONDOMINANTE")
						);
				liste.add(dom);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
		}
		return liste;
	}
	public int modifier(Dominante dom) {

		Connection con = null;
		PreparedStatement ps = null;
		int result = 0;

		try {
			con = getConnection();
			String sql = "UPDATE DOMINANTE SET NOMDOMINANTE = ?, DESCRIPTIONDOMINANTE = ? WHERE IDDOMINANTE = ?";
			ps = con.prepareStatement(sql);
			ps.setInt(1, dom.getIdDom());
			ps.setString(2, dom.getNomDom());
			ps.setString(3, dom.getDescriptionDom());
			result = ps.executeUpdate();

		}
		catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try { if (ps != null) ps.close(); if (con != null) con.close(); }
			catch (SQLException e) {}
		}
		return result;


	}
	public int supprimer(int id) {
		Connection con = null;
		PreparedStatement ps = null;
		int result = 0;
		try {
			con = getConnection();
			String sql = "DELETE FROM DOMINANTE WHERE IDDOMINANTE = ?";
			ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			result = ps.executeUpdate();	  
		} 	
		catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try { if (ps != null) ps.close(); if (con != null) con.close(); }
			catch (SQLException e) {}
		}
		return result;   	

	}	  
	public int supprimerTous() {
		Connection con = null;
		PreparedStatement ps = null;
		int result = 0;
		try {
			con = getConnection();
			String sql = "DELETE FROM DOMINANTE";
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
