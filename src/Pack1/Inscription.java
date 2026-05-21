package Pack1;
import Pack1.Etudiant;
import Pack1.Session;

public class Inscription {
	
	private int idInscription;
	private String dateInscription;
	private String statut;
	private int ordreChoix;
	private String emailEtudiant;
	private int idSession;
	
	public Inscription (int idInscription, String dateInscription,int ordreChoix, String statut, String emailEtudiant,int idSession) 
	{
		this.idInscription = idInscription;
		this.statut = statut;
		this.dateInscription = dateInscription;
		this.ordreChoix = ordreChoix;
		this.idSession=idSession;
		this.emailEtudiant=emailEtudiant;		
		
	}
	
	
	public int getIdInscription() {
		return idInscription;
	}
	public void setIdInscription(int idIscription) {
		this.idInscription = idIscription;
	}
	public String getDateInscription() {
		return dateInscription;
	}
	public void setDateInscription(String dateIscription) {
		this.dateInscription = dateIscription;
	}
	public String getStatut() {
		return statut;
	}
	public void setStatut(String statut) {
		this.statut = statut;
	}
	public int getOrdreChoix() {
		return ordreChoix;
	}
	public void setOrdreChoix(int ordreChoix) {
		this.ordreChoix = ordreChoix;
	}
	public int getIdSession() {
		return idSession;
	}
	public void setIdSession(int idSession) {
		this.idSession = idSession;
	}
	public String getEmail() {
			return emailEtudiant;
		}
	public void setEmail(String email) {
			this.emailEtudiant = email;
		}
	
	

}
