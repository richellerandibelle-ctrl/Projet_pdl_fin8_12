package Pack1;

public class Campagne {
	
	private int idCampagne;
	private String dateDebut;
	private String dateFin;
	private int nbreChoixMax;
	
	public Campagne (int idCampagne, String dateDebut, String dateFin, int nbreChoixMax)
	{
		this.idCampagne = idCampagne;
		this.dateDebut = dateDebut;
		this.dateFin = dateFin;
		this.nbreChoixMax = nbreChoixMax;
		
	}
	
	public int getIdCampagne() {
		return idCampagne;
	}
	public void setIdCampagne(int idCampagne) {
		this.idCampagne = idCampagne;
	}
	public String getDateDebut() {
		return dateDebut;
	}
	public void setDateDebut(String dateDebut) {
		this.dateDebut = dateDebut;
	}
	public String getDateFin() {
		return dateFin;
	}
	public void setDateFin(String dateFin) {
		this.dateFin = dateFin;
	}
	public int getNbreChoixMax() {
		return nbreChoixMax;
	}
	public void setNbreChoixMax(int nbreChoixMax) {
		this.nbreChoixMax = nbreChoixMax;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
