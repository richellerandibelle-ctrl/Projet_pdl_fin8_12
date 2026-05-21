package Pack1;

public class Dominante {

	private int idDom ;
	private String nomDom;
	private String descriptionDom;

	public Dominante(int idDom, String nomDom, String descriptionDom)
	{
		this.idDom = idDom;
		this.nomDom = nomDom;
		this.descriptionDom = descriptionDom;
		
	}
	
	
	public String getNomDom() {
		return nomDom;
	}
	public void setNomDom(String nomDom) {
		this.nomDom = nomDom;
	}
	public String getDescriptionDom() {
		return descriptionDom;
	}
	public void setDescriptionDom(String descriptionDom) {
		this.descriptionDom = descriptionDom;
	}
	public int getIdDom() {
		return idDom;
	}
	public void setIdDom(int idDom) {
		this.idDom = idDom;
	}
	
	
	
	
}
