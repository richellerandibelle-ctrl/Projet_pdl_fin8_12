package Dao;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
 
import Pack1.Etudiant;
 
public class EtudiantDao extends ConnectionDAO {
 
    public boolean existeDeja(String email) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        boolean existe = false;
 
        try {
            con = getConnection();
            String sql = "SELECT COUNT(*) FROM ETUDIANT WHERE EMAIL = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, email);
            rs = ps.executeQuery();
 
            if (rs.next()) {
                existe = rs.getInt(1) > 0;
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
 
        return existe;
    }
 
    public int ajouter(Etudiant etu) {
        Connection con = null;
        PreparedStatement ps = null;
        int resultat = 0;
 
        try {
            if (existeDeja(etu.getEmail())) {
                System.out.println("Étudiant déjà existant : " + etu.getEmail());
                return 0;
            }
 
            con = getConnection();
            String sql = "INSERT INTO ETUDIANT (EMAIL, MDP, NIVEAU) VALUES (?, ?, ?)";
            ps = con.prepareStatement(sql);
 
            ps.setString(1, etu.getEmail());
            ps.setString(2, etu.getMdp());
            ps.setInt(3, etu.getNiveauEtude());
 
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
    public boolean verifierConnexion(String email, String mdp) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = getConnection();
            String sql = "SELECT * FROM ETUDIANT WHERE EMAIL = ? AND MDP = ?";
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
 
    public List<Etudiant> lister() {
        List<Etudiant> liste = new ArrayList<>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
 
        try {
            con = getConnection();
            String sql = "SELECT * FROM ETUDIANT";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
 
            while (rs.next()) {
                Etudiant etu = new Etudiant(
                    rs.getString("EMAIL"),
                    rs.getString("MDP"),
                    rs.getInt("NIVEAU")
                );
                liste.add(etu);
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
 
    public int modifier(Etudiant etu) {
        Connection con = null;
        PreparedStatement ps = null;
        int result = 0;
 
        try {
            con = getConnection();
            String sql = "UPDATE ETUDIANT SET MDP = ?, NIVEAU = ? WHERE EMAIL = ?";
            ps = con.prepareStatement(sql);
 
            ps.setString(1, etu.getMdp());
            ps.setInt(2, etu.getNiveauEtude());
            ps.setString(3, etu.getEmail());
 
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
 
    public int supprimer(String email) {
        Connection con = null;
        PreparedStatement ps = null;
        int result = 0;
 
        try {
            con = getConnection();
            String sql = "DELETE FROM ETUDIANT WHERE EMAIL = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, email);
 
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