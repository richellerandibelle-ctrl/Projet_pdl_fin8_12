package GUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import Dao.StatistiquesDao;

public class DashboardGui extends JFrame {
    private StatistiquesDao dao = new StatistiquesDao();
    private JLabel lblTotal, lblCompletes, lblTaux;
    private DefaultListModel<String> modelNonInscrits = new DefaultListModel<>();
    private JComboBox<String> comboEmails = new JComboBox<>();
    private JTextArea areaPlanning = new JTextArea();

    public DashboardGui() {
        setTitle("Dashboard ESIGELEC - Gestion Inscriptions");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        
        // --- Onglet 1 : Statistiques ---
        JPanel p1 = new JPanel(new GridLayout(4, 1, 10, 10));
        p1.setBorder(new EmptyBorder(20, 40, 20, 40));
        lblTotal = new JLabel("Sessions : -");
        lblCompletes = new JLabel("Sessions Complètes : -");
        lblTaux = new JLabel("Taux Moyen : -");
        JButton btnUpdate = new JButton("Actualiser les données");
        btnUpdate.addActionListener(e -> rafraichirDonnees());
        p1.add(lblTotal); p1.add(lblCompletes); p1.add(lblTaux); p1.add(btnUpdate);
        tabs.addTab("Statistiques Globales", p1);

        // --- Onglet 2 : Non-Inscrits ---
        tabs.addTab("Étudiants non inscrits", new JScrollPane(new JList<>(modelNonInscrits)));

        // --- Onglet 3 : Planning ---
        JPanel p3 = new JPanel(new BorderLayout(10, 10));
        JPanel top = new JPanel();
        top.add(new JLabel("Email étudiant :"));
        top.add(comboEmails);
        JButton btnVoir = new JButton("Afficher Planning");
        btnVoir.addActionListener(e -> {
            String email = (String)comboEmails.getSelectedItem();
            if(email != null) areaPlanning.setText(dao.getPlanningByEmail(email));
        });
        top.add(btnVoir);
        p3.add(top, BorderLayout.NORTH);
        areaPlanning.setEditable(false);
        p3.add(new JScrollPane(areaPlanning), BorderLayout.CENTER);
        tabs.addTab("Planning Individuel", p3);

        add(tabs);
        rafraichirDonnees(); // Charger au lancement
    }

    private void rafraichirDonnees() {
        lblTotal.setText("Total des sessions : " + dao.nbSessionsTotal());
        lblCompletes.setText("Nombre de sessions complètes : " + dao.nbSessionsCompletes());
        lblTaux.setText(String.format("Taux de remplissage moyen : %.2f%%", dao.tauxRemplissageMoyen()));
        
        modelNonInscrits.clear();
        dao.getEtudiantsSansSession().forEach(modelNonInscrits::addElement);
        
        comboEmails.removeAllItems();
        dao.getAllEmails().forEach(comboEmails::addItem);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardGui().setVisible(true));
    }
}