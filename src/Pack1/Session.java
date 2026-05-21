package Pack1;

import java.util.ArrayList;

public class Session {
    private int idSession;
    private String date;
    private String heureDebut;
    private String heureFin;
    private int capaciteSession;
    private int nbrePlaceRestante;
    private int idCampagne;
    private int idDominante;
    private String nomDom;
    private int ordre;
    
    
    public Session(int idSession, String date, String heureDebut, String heureFin, int capaciteSession,
			int nbrePlaceRestante, int idCampagne,  int idDominante) {
		super();
		this.idSession = idSession;
		this.date = date;
		this.heureDebut = heureDebut;
		this.heureFin = heureFin;
		this.capaciteSession = capaciteSession;
		this.nbrePlaceRestante = nbrePlaceRestante;
		this.idCampagne = idCampagne;
		this.idDominante = idDominante;
		//this.nomDom=nomDom;
	}
	public Session (int idSession, String date, String heureDebut, String heureFin, int capacite,Dominante dominante, int nbrePlaceRestante)
    {
	  this.idSession = idSession;
	  this.date = date;
	  this.heureDebut=heureDebut;
	  this.heureFin = heureFin;
	  this.capaciteSession = capacite;
	  this.nbrePlaceRestante = nbrePlaceRestante;
    };
    public int getIdSession() {
        return idSession;
    }

    public void setIdSession(int idSession) {
        this.idSession = idSession;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getHeureD() {
        return heureDebut;
    }

    public void setHeureD(String heureDebut) {
        this.heureDebut = heureDebut;
    }

    public String getHeureF() {
        return heureFin;
    }

    public void setHeureF(String heureFin) {
        this.heureFin = heureFin;
    }

    public int getCapacite() {
        return capaciteSession;
    }

    public void setCapacite(int capaciteSession) {
        this.capaciteSession = capaciteSession;
    }
    /*creation des méthodes getPlaces,getCampagne, getDominante*/
    public int getNbrePlacesRest() {
        return nbrePlaceRestante ;
    }
    public int getIdCampagne() {
        return idCampagne;
    }
    public int getIdDominante() {
        return idDominante;
    }
    public String getNomDom() {
        return nomDom;
    }

    public void setNomDom(String nomDom) {
        this.nomDom = nomDom;
    }
    
    public int getOrdre() {
        return ordre;
    }

    public void setOrdre(int ordre) {
        this.ordre = ordre;
    }
    public String getTempsRestant() {
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yy HH:mm:ss");
            java.util.Date dateSession = sdf.parse(this.date + " " + this.heureDebut);
            java.util.Date maintenant = new java.util.Date();
            
            if (dateSession.before(maintenant)) {
                return "Fermée";
            }
            
            long diffMs = dateSession.getTime() - maintenant.getTime();
            long diffJours = diffMs / (1000 * 60 * 60 * 24);
            long diffHeures = (diffMs % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60);
            long diffMinutes = (diffMs % (1000 * 60 * 60)) / (1000 * 60);
            
            if (diffJours > 0) {
                return "Ferme dans " + diffJours + "j " + diffHeures + "h";
            } else if (diffHeures > 0) {
                return "Ferme dans " + diffHeures + "h " + diffMinutes + "min";
            } else if (diffMinutes > 0) {
                return "Ferme dans " + diffMinutes + "min";
            } else {
                return "Ferme très bientôt";
            }
        } catch (Exception e) {
            return "";
        }
    }

}
    
