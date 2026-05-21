package Dao;

import java.text.SimpleDateFormat;
import java.sql.*;
import java.sql.Connection;          // Pour la connexion
import java.sql.PreparedStatement;    // Pour tes requêtes
import java.sql.ResultSet;           // Pour lire les résultats
import java.sql.SQLException;        // Pour gérer les erreurs
import java.util.ArrayList;          // Pour ta liste d'étudiants
import java.util.List;               // Pour l'interface List
import Pack1.Session;
import Pack1.Campagne;
import Pack1.Dominante;
public class SessionDao extends ConnectionDAO {
	public int ajouter(Session s) {
	    Connection con = null;
	    PreparedStatement ps = null;
	    int result = 0;

	    try {
	        con = getConnection();
	        
	        // Convertir la date String (DD/MM/YYYY) en java.sql.Date
	        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
	        java.util.Date utilDate = sdf.parse(s.getDate());
	        java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
	        
	        String sql = "INSERT INTO SESSIONS (IDSESSION, DATESESSION, HEUREDEBUT, HEUREFIN, CAPACITE, NBREPLACEREST, IDCAMPAGNE, IDDOMINANTE) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
	        ps = con.prepareStatement(sql);
	        ps.setInt(1, s.getIdSession());
	        ps.setDate(2, sqlDate);               // ← changement ici
	        ps.setString(3, s.getHeureD());       // ← plus besoin de TO_TIMESTAMP
	        ps.setString(4, s.getHeureF());       // ← plus besoin de TO_TIMESTAMP
	        ps.setInt(5, s.getCapacite());
	        ps.setInt(6, s.getNbrePlacesRest());
	        ps.setInt(7, s.getIdCampagne());
	        ps.setInt(8, s.getIdDominante());

	        result = ps.executeUpdate();

	    } catch (java.text.ParseException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
	    }
	    return result;
	}
		

	public List<Session> lister() {

		List<Session> liste = new ArrayList<>();
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			con = getConnection();
			//String sql = "SELECT * FROM SESSIONS";
			String sql = "SELECT s.IDSESSION, TO_CHAR(s.DATESESSION, 'DD/MM/YYYY') AS DATE_FORMATEE, s.HEUREDEBUT, s.HEUREFIN, s.CAPACITE, s.NBREPLACEREST, s.IDCAMPAGNE, s.IDDOMINANTE, d.NOMDOMINANTE " +
		             "FROM SESSIONS s " +
		             "JOIN DOMINANTE d ON s.IDDOMINANTE = d.IDDOMINANTE";
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				// Campagne c = new Campagne(rs.getInt("CAMPAGNE_ID"));
				// Dominante d = new Dominante(rs.getInt("DOMINANTE_ID"), "", "");
			
						Session s = new Session(
							    rs.getInt("IDSESSION"),         // 1: idSession
							    rs.getString("DATE_FORMATEE"),  // 2: date
							    rs.getString("HEUREDEBUT"),     // 3: heureDebut
							    rs.getString("HEUREFIN"),       // 4: heureFin
							    rs.getInt("CAPACITE"),          // 5: capaciteSession
							    rs.getInt("NBREPLACEREST"),     // 6: nbrePlaceRestante ← CORRIGÉ
							    rs.getInt("IDCAMPAGNE"),        // 7: idCampagne ← CORRIGÉ
							    rs.getInt("IDDOMINANTE")        // 8: idDominante ← CORRIGÉ
							);
					
					s.setNomDom(rs.getString("NOMDOMINANTE"));  // Ligne ajoutée
				liste.add(s);
			}

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {

			try {

				if (rs != null) rs.close(); if (ps != null) ps.close(); if (con != null) con.close();

			} catch (SQLException e) {}

		}

		return liste;

	}
	
	public int modifier(Session s) {

		Connection con = null;
		PreparedStatement ps = null;
		int result = 0;

		try {

			con = getConnection();
			String sql = "UPDATE SESSIONS SET DATESESSION= TO_DATE(?,'DD/MM/YYYY'), HEUREDEBUT=?, HEUREFIN=?, CAPACITE=?, NBREPLACEREST=?, IDCAMPAGNE=?,IDDOMINANTE=? WHERE IDSESSION=?";

			ps = con.prepareStatement(sql);
			ps.setInt(1, s.getIdSession());
			ps.setString(2, s.getDate());
			ps.setString(3, s.getHeureD());
			ps.setString(4, s.getHeureF());
			ps.setInt(5, s.getCapacite());
			ps.setInt(6, s.getNbrePlacesRest());
			ps.setInt(7, s.getIdCampagne());
			ps.setInt(8, s.getIdDominante());

			result = ps.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {

			try {

				if (ps != null) ps.close(); if (con != null) con.close();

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


			String sql = "DELETE FROM SESSIONS WHERE IDSESSION = ?";

			ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			result = ps.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {

			try {

				if (ps != null) ps.close(); if (con != null) con.close();
			} catch (SQLException e) {}

		}
		return result;

	} 
}

