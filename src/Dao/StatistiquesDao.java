package Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StatistiquesDao {

    // Utilise ta classe ConnectionDAO pour obtenir la connexion
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(ConnectionDAO.URL, ConnectionDAO.LOGIN, ConnectionDAO.PASS);
    }

    public int nbSessionsTotal() {
        int total = 0;
        try (Connection c = getConnection();
             ResultSet rs = c.createStatement().executeQuery("SELECT COUNT(*) FROM SESSIONS")) {
            if (rs.next()) total = rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return total;
    }

    public int nbSessionsCompletes() {
        int count = 0;
        // On compte les sessions où CAPACITE est atteinte
        String sql = "SELECT COUNT(*) FROM SESSIONS WHERE (SELECT COUNT(*) FROM INSCRIPTIONS WHERE IDSESSION = SESSIONS.IDSESSION) >= CAPACITE";
        try (Connection c = getConnection();
             ResultSet rs = c.createStatement().executeQuery(sql)) {
            if (rs.next()) count = rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return count;
    }

    public double tauxRemplissageMoyen() {
        double taux = 0;
        String sql = "SELECT AVG((SELECT COUNT(*) FROM INSCRIPTIONS WHERE IDSESSION = SESSIONS.IDSESSION) * 100.0 / CAPACITE) FROM SESSIONS";
        try (Connection c = getConnection();
             ResultSet rs = c.createStatement().executeQuery(sql)) {
            if (rs.next()) taux = rs.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return taux;
    }

    public List<String> getEtudiantsSansSession() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT EMAIL, NIVEAU FROM ETUDIANT WHERE EMAIL NOT IN (SELECT EMAILETUDIANT FROM INSCRIPTIONS)";
        try (Connection c = getConnection();
             ResultSet rs = c.createStatement().executeQuery(sql)) {
            while (rs.next()) {
                list.add(rs.getString("EMAIL") + " | Niveau: " + rs.getString("NIVEAU"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<String> getAllEmails() {
        List<String> list = new ArrayList<>();
        try (Connection c = getConnection();
             ResultSet rs = c.createStatement().executeQuery("SELECT EMAIL FROM ETUDIANT")) {
            while (rs.next()) list.add(rs.getString("EMAIL"));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public String getPlanningByEmail(String email) {
        StringBuilder sb = new StringBuilder();
        String sql = "SELECT s.IDSESSION, s.DATESESSION, s.HEUREDEBUT, s.HEUREFIN, d.NOMDOMINANTE " +
                "FROM SESSIONS s " +
                "JOIN INSCRIPTIONS i ON s.IDSESSION = i.IDSESSION " +
                "JOIN DOMINANTE d ON s.IDDOMINANTE = d.IDDOMINANTE " +
                "WHERE i.EMAILETUDIANT = ? " +
                "ORDER BY s.DATESESSION";
    
        try (Connection c = getConnection();
             PreparedStatement pst = c.prepareStatement(sql)) {
            pst.setString(1, email);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {

            	sb.append("Session :  ").append(rs.getString(5))
            	.append("\n  Date  ").append(rs.getString(2))
            	.append("  |  Heure debut: ").append(rs.getString(3))
            	.append(" - Heure Fin: ").append(rs.getString(4))
            	.append("\n");


            }
        } catch (SQLException e) { e.printStackTrace(); }
        return sb.length() > 0 ? sb.toString() : "Aucune inscription trouvée.";
    }
    public void sauvegarderStats(int idCampagne) {
        Connection con = null;
        PreparedStatement psInsert = null;
        PreparedStatement psUpdate = null;
        PreparedStatement psCheck = null;
        ResultSet rs = null;

        try {
            con = getConnection();
            con.setAutoCommit(false);

            // 1. Calculer les stats (en réutilisant tes méthodes)
            int totalSessions = nbSessionsTotal();
            int sessionsCompletes = nbSessionsCompletes();
            double taux = tauxRemplissageMoyen();

            // 2. Vérifier si une ligne existe déjà pour cette campagne
            String sqlCheck = "SELECT COUNT(*) FROM STATISTIQUES WHERE IDCAMPAGNE = ?";
            psCheck = con.prepareStatement(sqlCheck);
            psCheck.setInt(1, idCampagne);
            rs = psCheck.executeQuery();
            boolean existe = rs.next() && rs.getInt(1) > 0;

            if (existe) {
                // UPDATE
                String sqlUpdate = "UPDATE STATISTIQUES SET NBRE_TOTAL_SESSIONS = ?, NBRE_SESSION_COMPLETE = ?, TAUX_REMPLISSAGE = ? WHERE IDCAMPAGNE = ?";
                psUpdate = con.prepareStatement(sqlUpdate);
                psUpdate.setInt(1, totalSessions);
                psUpdate.setInt(2, sessionsCompletes);
                psUpdate.setDouble(3, taux);
                psUpdate.setInt(4, idCampagne);
                psUpdate.executeUpdate();
                System.out.println("Statistiques mises à jour pour la campagne " + idCampagne);
            } else {
                // INSERT (il faut une séquence)
                String sqlInsert = "INSERT INTO STATISTIQUES (IDSTATISTIQUE, NBRE_TOTAL_SESSIONS, NBRE_SESSION_COMPLETE, TAUX_REMPLISSAGE, IDCAMPAGNE) " +
                                   "VALUES (SEQ_STATISTIQUE.NEXTVAL, ?, ?, ?, ?)";
                psInsert = con.prepareStatement(sqlInsert);
                psInsert.setInt(1, totalSessions);
                psInsert.setInt(2, sessionsCompletes);
                psInsert.setDouble(3, taux);
                psInsert.setInt(4, idCampagne);
                psInsert.executeUpdate();
                System.out.println("Statistiques insérées pour la campagne " + idCampagne);
            }

            con.commit();

        } catch (SQLException e) {
            System.err.println("Erreur sauvegarde stats : " + e.getMessage());
            try { if (con != null) con.rollback(); } catch (SQLException ex) {}
        } finally {
            try { if (rs != null) rs.close(); if (psCheck != null) psCheck.close();
                  if (psUpdate != null) psUpdate.close(); if (psInsert != null) psInsert.close();
                  if (con != null) con.close(); } catch (SQLException e) {}
        }
    }
}