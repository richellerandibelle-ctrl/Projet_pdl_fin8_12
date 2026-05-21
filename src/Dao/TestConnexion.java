/*package Dao;

import Pack1.Etudiant;
import java.util.List;
import Pack1.Admin;
import Pack1.Dominante;
import Pack1.Inscription;
import Pack1.Session;
public class TestConnexion {
	public static void main(String[] args) {
		// 1. On crée le DAO
		EtudiantDao daoE = new EtudiantDao();
		AdminDao daoA= new AdminDao();
		DominanteDao  daoD=new DominanteDao();
		InscriptionDao daoI=new InscriptionDao();
		SessionDao daoS=new SessionDao();
		daoA.supprimerTous();  // Les admins
		daoI.supprimerTous();  // D'abord les inscriptions (clé étrangère)
		//daoE.supprimer();  // Ensuite les étudiants
		daoD.supprimerTous();  // Les dominantes
		//daoS.supprimer();
		System.out.println("--- Base nettoyée ---");
		System.out.println("--- Tentative d'ajout d'un étudiant ---");

		// 2. On crée un étudiant de test (Email, Mdp, Niveau)
		// Note: l'ID est mis à 0 car ton constructeur le demande mais ta table ne l'utilise pas
		Etudiant testEtu = new Etudiant("testetu@esigelec.fr","12345",5);
		Etudiant testEtu1 = new Etudiant("Satou@esigelec.fr","200701",4);
		Admin adm = new Admin("admin2@gmail.com","12356","adminsecondaire");
		Dominante dom=new Dominante(1,"IT","Informatique");
		Dominante dom1 =new Dominante(2,"BD","bASE DOnées");

		Inscription ins=new Inscription (1,"20-21-56",2,"ouvert","testu@esigelec.fr",1);
		Session s= new Session(1,"20/12/2007","11","12",30,20,5,4);
		

		// 3. On essaie de l'ajouter
		int resultat = daoE.ajouter(testEtu);
		int resultat1= daoE.ajouter(testEtu1);
		daoA.ajouter(adm);
		daoD.ajouter(dom);
		daoD.ajouter(dom1);

		daoI.ajouter(ins);
		daoS.ajouter(s);

		if (resultat > 0 && resultat1 > 0) {
			System.out.println("Succès ! L'étudiant a été ajouté à Oracle.");
		} else {
			System.err.println("Échec... L'étudiant n'a pas été ajouté.");
		}

		// 4. On vérifie si on peut lire la table
		System.out.println("\n--- Liste des étudiants en base ---");
		List<Etudiant> liste = daoE.lister();
		for (Etudiant e : liste) {
			System.out.println("Email: " + e.getEmail() + " | Niveau: " + e.getNiveauEtude());
		}
		System.out.println("\n--- Liste des administrateurs en base ---");
		List<Admin> listea = daoA.lister();
		for (Admin a : listea) {
			System.out.println("Email: " + a.getEmail() + " | Fonction: " + a.getFonction());
		}
		System.out.println("\n--- Liste des Dominantes en base ---");
		List<Dominante> listed = daoD.lister();
		for (Dominante a : listed) {
			System.out.println("Nom: " + a.getNomDom() + " | Description: " + a.getDescriptionDom());
		}
		System.out.println("\n--- Liste des inscriptions en base ---");
		/*List<Inscription> listei = daoI.lister();
		
		for (Inscription i : listei) {
			System.out.println("id: " + i.getIdInscription() + " | Date: " + i.getDateInscription()  +" | ordre: " + i.getOrdreChoix()+ " | Statut: " + i.getStatut() + " | emailEtudiant: " + i.getEmail() +" | ordre: " + i.getIdSession());

		}
		System.out.println("\n--- Liste des sessions en base ---");
		List<Session> listes = daoS.lister();
		
		for (Session ses : listes) {
			System.out.println("id: " + ses.getIdSession() + " | DateD: " + ses.getDate()  + " | HeureD: " + ses.getHeureD() + " | HeureF: " + ses.getHeureF() + "| ordre: " + "Capacite: " + ses.getCapacite() + " |Nbreplaces: " + ses.getNbrePlacesRest() + " | idC: " + ses.getIdCampagne() );
		}
	}
}*/
