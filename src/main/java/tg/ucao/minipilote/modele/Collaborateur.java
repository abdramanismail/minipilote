package tg.ucao.minipilote.modele;

public class Collaborateur extends Personne {
    private final String matricule;
    private String poste;
    private double capaciteHebdo;
    private boolean actif;

    public Collaborateur(String matricule, String nom, String prenom,
                         String email, String poste, double capaciteHebdo) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.poste = poste;
        this.capaciteHebdo = capaciteHebdo;
        this.actif = true;
    }
    
    

    public String getPoste() {
		return poste;
	}



	public void setPoste(String poste) {
		this.poste = poste;
	}



	public double getCapaciteHebdo() {
		return capaciteHebdo;
	}



	public void setCapaciteHebdo(double capaciteHebdo) {
		this.capaciteHebdo = capaciteHebdo;
	}



	public boolean isActif() {
		return actif;
	}



	public void setActif(boolean actif) {
		this.actif = actif;
	}



	public String getMatricule() {
		return matricule;
	}



	public void desactiver() {
        this.actif = false;
    }

    @Override
    public String description() {
        return getNomComplet() + " - " + poste;
    }
}