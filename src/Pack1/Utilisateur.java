package Pack1;

public class Utilisateur {
	//private int idUser;
	private String email;
	private String mdp;
	
	public Utilisateur(String email,String mdp) {
		
			this.email=email;
			this.mdp=mdp;
		}
	public void SeConnecter() {
		System.out.print("Veuillez entrer votre email:");
		System.out.print("Veuillez entrer votre mot de passe");
		
	}
	
	public void seDeconnecter(){
		System.out.print("Voulez vous vous déconnecter?Si oui cliquez sur oui");
		
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMdp() {
		return mdp;
	}
	public void setMdp(String mdp) {
		this.mdp = mdp;
	}
	
}
