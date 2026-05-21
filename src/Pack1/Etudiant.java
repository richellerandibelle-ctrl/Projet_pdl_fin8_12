package Pack1;

public class Etudiant extends Utilisateur {
	
	private int niveauEtude;
	
	public Etudiant (String email,String mdp,int niveauEtude) {
		super(email,mdp);
		this.niveauEtude=niveauEtude;
		
		
	}

	public int getNiveauEtude() {
		return niveauEtude;
	}

	public void setNiveauEtude(int niveauEtude) {
		this.niveauEtude = niveauEtude;
	}

}
