package GUI;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import Dao.EtudiantDao;
import Dao.AdminDao;


public class LoginGUI extends JFrame {
    private JTextField txtEmail;
    private JPasswordField txtMdp;

    public LoginGUI() {
        setTitle("Connexion - Gestion Académique");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal avec un peu de marge
        JPanel contentPane = new JPanel(new GridLayout(5, 1, 10, 10));
        contentPane.setBorder(new EmptyBorder(30, 50, 30, 50));
        contentPane.setBackground(Color.GRAY);

        JLabel lblTitle = new JLabel("Bienvenue", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Times New Roman", Font.BOLD, 20));
        
        txtEmail = new JTextField();
        txtEmail.setBorder(BorderFactory.createTitledBorder("Email"));
        
        txtMdp = new JPasswordField();
        txtMdp.setBorder(BorderFactory.createTitledBorder("Mot de passe"));

        JButton btnLogin = new JButton("Se connecter");
        btnLogin.setBackground(new Color(70, 130, 180));
        btnLogin.setForeground(Color.YELLOW);
        btnLogin.setFocusPainted(false);

        btnLogin.addActionListener(e -> tenterConnexion());

        contentPane.add(lblTitle);
        contentPane.add(txtEmail);
        contentPane.add(txtMdp);
        contentPane.add(new JLabel("")); // Espace vide
        contentPane.add(btnLogin);

        add(contentPane);
    }

    private void tenterConnexion() {
        String email = txtEmail.getText();
        String mdp = new String(txtMdp.getPassword());

        if (email.isEmpty() || mdp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.");
            return;
        }

        
        
        if (email.toLowerCase().contains("admin")) {
        	AdminDao dao=new AdminDao();
        	boolean accesAdmin=dao.verifierConnexionAdmin(email,mdp);
       
        	if(accesAdmin) {
            JOptionPane.showMessageDialog(this, "Connexion Administrateur réussie !");
            new DashboardGui().setVisible(true); // Ouvre ton dashboard existant
            this.dispose(); // Ferme la fenêtre de login
            
        	} else { 
        		JOptionPane.showMessageDialog(this, "Email ou mot de passe incorrect", "Erreur", JOptionPane.ERROR_MESSAGE);
            	//JOptionPane.showMessageDialog(this, "Mot de passe ou identifiant incorrect,réessayer",JOptionPane.ERROR_MESSAGE);
            	
            }
            
        }else {   
           // Verification en base de données
        	EtudiantDao dao=new EtudiantDao();
        	boolean accesAutorise=dao.verifierConnexion(email,mdp);
           //Entre ici à la seule  
         if(accesAutorise) {
            JOptionPane.showMessageDialog(this, "Connexion Étudiant réussie !");
            new InscriptionEtudiantGui(email).setVisible(true); // Ouvre l'interface d'inscription
            this.dispose();
            
        } else { 
        	JOptionPane.showMessageDialog(this, "Email ou mot de passe incorrect, réessayer", "Erreur de connexion", JOptionPane.ERROR_MESSAGE);
        	
        }
    }

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginGUI().setVisible(true));
    }
}