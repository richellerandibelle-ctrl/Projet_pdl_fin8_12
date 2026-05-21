package GUI;

import javax.swing.*;
import java.awt.*;
import Dao.SessionDao;
import Dao.InscriptionDao;
import Pack1.Session;
import java.util.List;
import javax.swing.border.EmptyBorder;
import Pack1.Inscription;
public class InscriptionEtudiantGui extends JFrame {
    private String emailEtudiant;
    private JComboBox<String> comboSessions;
    private SessionDao sessionDao = new SessionDao();
    private InscriptionDao inscriptionDao = new InscriptionDao();
    private JComboBox<Integer> comboOrdre;

    public InscriptionEtudiantGui(String email) {
        this.emailEtudiant = email;
        setTitle("Espace Inscription - " + email);
        setSize(500, 250);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblInfo = new JLabel("Choisissez une session disponible :", SwingConstants.CENTER);
        lblInfo.setBorder(new EmptyBorder(20, 0, 10, 0));
        add(lblInfo, BorderLayout.NORTH);

        comboSessions = new JComboBox<>();
        chargerSessions();
        
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 1, 10, 10));
        centerPanel.add(comboSessions);

        JPanel ordrePanel = new JPanel();
        ordrePanel.add(new JLabel("Ordre de préférence :"));
        comboOrdre = new JComboBox<>();
        ordrePanel.add(comboOrdre);
        centerPanel.add(ordrePanel);
        remplirOrdresDisponibles();

        add(centerPanel, BorderLayout.CENTER);
        
        remplirOrdresDisponibles();

        JPanel panelBoutons = new JPanel();
        panelBoutons.setLayout(new FlowLayout());

        JButton btnInscrire = new JButton("Valider l'inscription");
        btnInscrire.addActionListener(e -> procederInscription());

        JButton btnMesInscriptions = new JButton("Voir mes inscriptions");
        btnMesInscriptions.addActionListener(e -> afficherMesInscriptions());

        panelBoutons.add(btnInscrire);
        panelBoutons.add(btnMesInscriptions);

        add(panelBoutons, BorderLayout.SOUTH); 
    }
    private String formaterDate(String dateComplete) {
        if (dateComplete == null || dateComplete.isEmpty()) return "";
        // Supposons que dateComplete soit au format "YYYY-MM-DD HH:MM:SS.f"
        String partieDate = dateComplete.split(" ")[0]; // "YYYY-MM-DD"
        String[] elements = partieDate.split("-");
        if (elements.length == 3) {
            return elements[2] + "/" + elements[1] + "/" + elements[0]; // "DD/MM/YYYY"
        }
        return dateComplete;
    }
      
    private void chargerSessions() {
        List<Session> sessionsInscrit = inscriptionDao.getSessionsByEtudiant(emailEtudiant);
        List<Session> toutesSessions = sessionDao.lister();
        
        
        
        for (Session s : toutesSessions) {
        	System.out.println("Session " + s.getIdSession() + " places lues : " + s.getNbrePlacesRest());
            boolean dejaInscrit = false;
            for (Session inscrit : sessionsInscrit) {
                if (inscrit.getIdSession() == s.getIdSession()) {
                    dejaInscrit = true;
                    break;
                }
            }
            
            if (!dejaInscrit && !s.getTempsRestant().equals("Fermée")) {
                String affichage = s.getIdSession() + " | " +
                                   s.getIdDominante() + " - " +
                                   s.getNomDom() + " | " +
                                   s.getDate() + " | " +
                                   s.getHeureD() +
                                   " | Places: " + s.getNbrePlacesRest() +
                                   " | " + s.getTempsRestant();
                comboSessions.addItem(affichage);
            }
        }
    }
 
    
    private void remplirOrdresDisponibles() {
        comboOrdre.removeAllItems();
        
        // Nombre total de sessions disponibles
        int totalSessions = sessionDao.lister().size();
        
        // Liste des ordres déjà utilisés par l'étudiant
        List<Integer> ordresUtilises = inscriptionDao.getOrdresByEtudiant(emailEtudiant);
        
        // Proposer tous les ordres de 1 à totalSessions, sauf ceux déjà pris
        for (int i = 1; i <= totalSessions; i++) {
            if (!ordresUtilises.contains(i)) {
                comboOrdre.addItem(i);
            }
        }
    }
    private void procederInscription() {
        String selection = (String) comboSessions.getSelectedItem();
        if (selection != null) {
            int idSession = Integer.parseInt(selection.split(" \\| ")[0]);
            int ordre = (int) comboOrdre.getSelectedItem();
            
            boolean succes = inscriptionDao.inscrire(emailEtudiant, idSession, ordre);
            
            if (succes) {
                JOptionPane.showMessageDialog(this, "Inscription enregistrée (ordre " + ordre + ")");
                remplirOrdresDisponibles();
                rafraichirSessions();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'inscription.");
            }
        }
    }
  
    private void afficherMesInscriptions() {
        List<Session> mesSessions = inscriptionDao.getSessionsByEtudiant(emailEtudiant);
        
        if (mesSessions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vous n'êtes inscrit à aucune session.");
            return;
        }
        
        // Construire le message avec numérotation
        StringBuilder sb = new StringBuilder("Vos inscriptions :\n\n");
        int index = 1;
        for (Session s : mesSessions) {
        	sb.append(index).append(" - Ordre ").append(s.getOrdre())
        	  .append(" | Session ID : ").append(s.getIdSession())
              .append(" | Dominante : ").append(s.getNomDom())
              .append(" | Date : ").append(formaterDate(s.getDate()))
              .append(" | Heure : ").append(s.getHeureD())
              .append("\n");
            index++;
        }
        
        sb.append("\nEntrez l'id de la session à supprimer (0 pour annuler) :");
        
        String input = JOptionPane.showInputDialog(this, sb.toString());
        if (input != null) {
            try {
                int choix = Integer.parseInt(input);
                if (choix >= 1 && choix <= mesSessions.size()) {
                    Session sessionASupprimer = mesSessions.get(choix - 1);
                    int confirmation = JOptionPane.showConfirmDialog(this,
                        "Voulez-vous vraiment vous désinscrire de :\n" +
                        "Session " + sessionASupprimer.getIdSession() + " | " +
                        sessionASupprimer.getNomDom() + " | " +
                        formaterDate(sessionASupprimer.getDate()) + " | " +
                        sessionASupprimer.getHeureD(),
                        "Confirmation de désinscription",
                        JOptionPane.YES_NO_OPTION);
                        
                    if (confirmation == JOptionPane.YES_OPTION) {
                        boolean succes = inscriptionDao.desinscrire(emailEtudiant, sessionASupprimer.getIdSession());
                        if (succes) {
                            JOptionPane.showMessageDialog(this, "Désinscription effectuée avec succès.");
                            rafraichirSessions();              
                            remplirOrdresDisponibles();        
                            afficherMesInscriptions(); 
                            rafraichirSessions(); 
                        } else {
                            JOptionPane.showMessageDialog(this, "Erreur lors de la désinscription.");
                        }
                    }
                } else if (choix != 0) {
                    JOptionPane.showMessageDialog(this, "Numéro invalide.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Veuillez entrer un nombre valide.");
            }
        }
    }
    public void rafraichirSessions() {
    	//System.out.println("rafraichirSessions appelée");
        comboSessions.removeAllItems();
        chargerSessions();
    
}
    
    
}