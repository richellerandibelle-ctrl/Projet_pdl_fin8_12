
/*Cette classe concerne uniquement l'admin ansi que toutes les actions qu'il effectue*/
package Pack1;

import java.util.Scanner;
public class Admin extends Utilisateur {
	Scanner sc=new Scanner(System.in);
	private String fonction;
	
	public Admin(String email,String mdp,String fonction) {
		super(email,mdp);
		this.setFonction(fonction);
	}

	public String getFonction() {
		return fonction;
	}

	public void setFonction(String fonction) {
		this.fonction = fonction;
	}
}


