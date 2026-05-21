package Dao;

import Pack1.Session;
import Pack1.Inscription;
import Pack1.Etudiant;
import Pack1.Session;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Dao.StatistiquesDao;
 
import Pack1.Inscription;

public class InscriptionDao extends ConnectionDAO {
 
    public int ajouter(Inscription ins) {
        Connection con = null;
        PreparedStatement ps = null;
        int resultat = 0;
 
        try {
            con = getConnection();
 
            String sql = "INSERT INTO INSCRIPTIONS (IDINSCRIPTION, DATEINSCRIPTION, ORDRECHOIX,STATUT, EMAILETUDIANT, IDSESSION) VALUES (?, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
 
            ps.setInt(1, ins.getIdInscription());
            ps.setString(2, ins.getDateInscription());
            ps.setString(3, ins.getStatut());
            ps.setInt(4, ins.getOrdreChoix());
            ps.setString(5, ins.getEmail());
            ps.setInt(6, ins.getIdSession());
 
            resultat = ps.executeUpdate();
 
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout : " + e.getMessage());
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {}
        }
 
        return resultat;
    }
    
 
    public int modifier(Inscription ins) {
        Connection con = null;
        PreparedStatement ps = null;
        int result = 0;
 
        try {
            con = getConnection();
 
            String sql = "UPDATE INSCRIPTIONS SET DATEINSCRIPTION = ?, ORDRECHOIX = ?, STATUT = ?, EMAILETUDIANT = ?, IDSESSION = ? WHERE IDINSCRIPTION = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, ins.getDateInscription());
            ps.setString(2, ins.getStatut());
            ps.setInt(3, ins.getOrdreChoix());
            ps.setString(4, ins.getEmail());
            ps.setInt(5, ins.getIdSession());
            ps.setInt(6, ins.getIdInscription());
 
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
 
            String sql = "DELETE FROM INSCRIPTIONS WHERE IDINSCRIPTION = ?";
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
    public int supprimerTous() {
    	   Connection con = null;
    	   PreparedStatement ps = null;
    	   int result = 0;
    	   try {
    	       con = getConnection();
    	       String sql = "DELETE FROM INSCRIPTIONS";
    	       ps = con.prepareStatement(sql);
    	       result = ps.executeUpdate();
    	   } catch (SQLException e) {
    	       e.printStackTrace();
    	   } finally {
    	       try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
    	   }
    	   return result;
    	}
    // Cette méthode permet d'inscrire l'étudiant avec juste son email et l'ID de session
    
    public boolean inscrire(String email, int idSession, int ordreChoix) {
        Connection con = null;
        PreparedStatement psInsert = null;
        PreparedStatement psUpdate = null;
        PreparedStatement psVerif = null;
        ResultSet rs = null;
        boolean succes = false;

        try {
            con = getConnection();
            con.setAutoCommit(false);

            // 1. Vérifier qu'il reste des places
            String sqlVerif = "SELECT NBREPLACEREST FROM SESSIONS WHERE IDSESSION = ? FOR UPDATE";
            psVerif = con.prepareStatement(sqlVerif);
            psVerif.setInt(1, idSession);
            rs = psVerif.executeQuery();
            
            if (rs.next()) {
                int placesRestantes = rs.getInt("NBREPLACEREST");
                if (placesRestantes <= 0) {
                    return false; // Plus de places disponibles
                }
                
                // 2. Décrémenter NBREPLACEREST
                String sqlUpdate = "UPDATE SESSIONS SET NBREPLACEREST = NBREPLACEREST - 1 WHERE IDSESSION = ?";
                psUpdate = con.prepareStatement(sqlUpdate);
                psUpdate.setInt(1, idSession);
                psUpdate.executeUpdate();
                
                // 3. Insérer l'inscription
                String sqlInsert = "INSERT INTO INSCRIPTIONS (IDINSCRIPTION, DATEINSCRIPTION, ORDRECHOIX, STATUT, EMAILETUDIANT, IDSESSION) " +
                                   "VALUES (SEQ_INSCRIPTION.NEXTVAL, SYSDATE, ?, 'ouvert', ?, ?)";
                psInsert = con.prepareStatement(sqlInsert);
                psInsert.setInt(1, ordreChoix);
                psInsert.setString(2, email);
                psInsert.setInt(3, idSession);
                psInsert.executeUpdate();
                
                con.commit();
                succes = true;
                StatistiquesDao statsDao = new StatistiquesDao();
                statsDao.sauvegarderStats(1);
            } else {
                con.rollback();
            }

        } catch (SQLException e) {
            System.err.println("Erreur SQL lors de l'inscription : " + e.getMessage());
            try { if (con != null) con.rollback(); } catch (SQLException ex) {}
        } finally {
            try { if (rs != null) rs.close(); if (psVerif != null) psVerif.close(); 
                  if (psUpdate != null) psUpdate.close(); if (psInsert != null) psInsert.close(); 
                  if (con != null) con.close(); } catch (SQLException e) {}
        }
        return succes;
    }
    
 
   
   public List<Inscription> getByEtudiant(String email) {
	    List<Inscription> liste = new ArrayList<>();
	    Connection con = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    String sql = "SELECT IDINSCRIPTION, DATEINSCRIPTION, ORDRECHOIX, STATUT, EMAILETUDIANT, IDSESSION " +
	                 "FROM INSCRIPTIONS WHERE EMAILETUDIANT = ?";
	    try {
	        con = getConnection();
	        ps = con.prepareStatement(sql);
	        ps.setString(1, email);
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            Inscription ins = new Inscription(
	                rs.getInt("IDINSCRIPTION"),
	                rs.getTimestamp("DATEINSCRIPTION").toString(),
	                rs.getInt("ORDRECHOIX"),
	                rs.getString("STATUT"),
	                rs.getString("EMAILETUDIANT"),
	                rs.getInt("IDSESSION")
	            );
	            liste.add(ins);
	        }
	    } catch (SQLException e) {
	        System.err.println("Erreur getByEtudiant : " + e.getMessage());
	    } finally {
	        try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
	    }
	    return liste;
	}
   
   public List<Session> getSessionsByEtudiant(String email) {
	    List<Session> liste = new ArrayList<>();
	    Connection con = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    String sql = "SELECT s.IDSESSION, s.CAPACITE, s.IDDOMINANTE, s.IDCAMPAGNE, s.NBREPLACEREST, " +
	             "s.DATESESSION, s.HEUREDEBUT, s.HEUREFIN, d.NOMDOMINANTE, i.ORDRECHOIX " +
	             "FROM SESSIONS s " +
	             "JOIN INSCRIPTIONS i ON i.IDSESSION = s.IDSESSION " +
	             "JOIN DOMINANTE d ON s.IDDOMINANTE = d.IDDOMINANTE " +
	             "WHERE i.EMAILETUDIANT = ? " +
	             "ORDER BY i.ORDRECHOIX ASC";
	    try {
	        con = getConnection();
	        ps = con.prepareStatement(sql);
	        ps.setString(1, email);
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            Session session = new Session(
	                rs.getInt("IDSESSION"),
	                rs.getString("DATESESSION"),
	                rs.getString("HEUREDEBUT"),
	                rs.getString("HEUREFIN"),
	                rs.getInt("CAPACITE"),
	                rs.getInt("IDDOMINANTE"),
	                rs.getInt("NBREPLACEREST"),
	                rs.getInt("IDCAMPAGNE")
	            );
	            session.setNomDom(rs.getString("NOMDOMINANTE"));
	            session.setOrdre(rs.getInt("ORDRECHOIX"));
	            liste.add(session);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
	    }
	    return liste;
	}
   
   public boolean desinscrire(String email, int idSession) {
	    Connection con = null;
	    PreparedStatement psDelete = null;
	    PreparedStatement psUpdate = null;
	    boolean succes = false;

	    try {
	        con = getConnection();
	        con.setAutoCommit(false);
	        
	        // 1. Supprimer l'inscription
	        String sqlDelete = "DELETE FROM INSCRIPTIONS WHERE EMAILETUDIANT = ? AND IDSESSION = ?";
	        psDelete = con.prepareStatement(sqlDelete);
	        psDelete.setString(1, email);
	        psDelete.setInt(2, idSession);
	        int rows = psDelete.executeUpdate();
	        
	        if (rows > 0) {
	            // 2. Réincrémenter les places
	            String sqlUpdate = "UPDATE SESSIONS SET NBREPLACEREST = NBREPLACEREST + 1 WHERE IDSESSION = ?";
	            psUpdate = con.prepareStatement(sqlUpdate);
	            psUpdate.setInt(1, idSession);
	            psUpdate.executeUpdate();
	            
	            con.commit();
	            succes = true;
	            StatistiquesDao statsDao = new StatistiquesDao();
	            statsDao.sauvegarderStats(1);
	        } else {
	            con.rollback();
	        }

	    } catch (SQLException e) {
	        System.err.println("Erreur SQL lors de la désinscription : " + e.getMessage());
	        try { if (con != null) con.rollback(); } catch (SQLException ex) {}
	    } finally {
	        try { if (psDelete != null) psDelete.close(); if (psUpdate != null) psUpdate.close(); if (con != null) con.close(); } catch (SQLException e) {}
	    }
	    return succes;
	}
 
   
    public List<Integer> getOrdresByEtudiant(String email) {
        List<Integer> ordres = new ArrayList<>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "SELECT ORDRECHOIX FROM INSCRIPTIONS WHERE EMAILETUDIANT = ?";
        try {
            con = getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, email);
            rs = ps.executeQuery();
            while (rs.next()) {
                ordres.add(rs.getInt("ORDRECHOIX"));
            }
        } catch (SQLException e) {
            System.err.println("Erreur getOrdresByEtudiant : " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException e) {}
        }
        return ordres;
    }
    
   
}