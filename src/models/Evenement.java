package models;

public abstract class Evenement {
    protected int idEvenement;
    protected String nomEvenement;
    protected String heureDebut;
    protected String heureFin;
    protected String lieu;
    protected String description;
    protected int capaciteMax;
    protected int nbreInscrits;
    protected String typeEvenement; //mettez ici conference wala atelier wala evenement social
    protected String organisateur;
    protected String statut; //les filles ici ouvert , complet , annulé ou terminé
    
    
    public Evenement(int idEvenement, String nomEvenement, String heureDebut, String heureFin, String lieu,
            String description, int capaciteMax, int nbreInscrits, String typeEvenement, String organisateur,
            String statut) {
        super();
        this.idEvenement = idEvenement;
        this.nomEvenement = nomEvenement;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.lieu = lieu;
        this.description = description;
        this.capaciteMax = capaciteMax;
        this.nbreInscrits = Math.min(nbreInscrits, capaciteMax); // Ensure nbreInscrits doesn't exceed capacity
        this.typeEvenement = typeEvenement;
        this.organisateur = organisateur;
        this.statut = statut;
    }


    public Evenement() {
        super();
    }


    public int getIdEvenement() {
        return idEvenement;
    }


    public void setIdEvenement(int idEvenement) {
        this.idEvenement = idEvenement;
    }


    public String getNomEvenement() {
        return nomEvenement;
    }


    public void setNomEvenement(String nomEvenement) {
        this.nomEvenement = nomEvenement;
    }


    public String getHeureDebut() {
        return heureDebut;
    }


    public void setHeureDebut(String heureDebut) {
        this.heureDebut = heureDebut;
    }


    public String getHeureFin() {
        return heureFin;
    }


    public void setHeureFin(String heureFin) {
        this.heureFin = heureFin;
    }


    public String getLieu() {
        return lieu;
    }


    public void setLieu(String lieu) {
        this.lieu = lieu;
    }


    public String getDescription() {
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }


    public int getCapaciteMax() {
        return capaciteMax;
    }


    public void setCapaciteMax(int capaciteMax) {
        this.capaciteMax = capaciteMax;
    }


    public int getNbreInscrits() {
        return nbreInscrits;
    }


    public void setNbreInscrits(int nbreInscrits) {
        this.nbreInscrits = Math.min(nbreInscrits, capaciteMax); // Ensure it doesn't exceed capacity
    }


    public String getTypeEvenement() {
        return typeEvenement;
    }


    public void setTypeEvenement(String typeEvenement) {
        this.typeEvenement = typeEvenement;
    }


    public String getOrganisateur() {
        return organisateur;
    }


    public void setOrganisateur(String organisateur) {
        this.organisateur = organisateur;
    }


    public String getStatut() {
        return statut;
    }


    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public abstract void afficherDetails();
    public abstract double CalculerCout();
    public abstract boolean necessiteInscription();
    
    public boolean validerEvenement() {
        // Check if event name is valid
        if (nomEvenement == null || nomEvenement.isEmpty()) {
            return false;
        }
        
        // Check if capacity is positive
        if (capaciteMax <= 0) {
            return false;
        }
        
        // Check if other critical fields are not null
        if (lieu == null || lieu.isEmpty() || 
            heureDebut == null || heureDebut.isEmpty() ||
            heureFin == null || heureFin.isEmpty() ||
            typeEvenement == null || typeEvenement.isEmpty() ||
            organisateur == null || organisateur.isEmpty()) {
            return false;
        }
        
        // Check if number of registered is not negative
        if (nbreInscrits < 0) {
            return false;
        }
        
        return true;
    }
    
    public boolean estComplet() {
        return nbreInscrits >= capaciteMax;
    }
    
    public void annulerEvenement() {
        this.statut = "Annulé";
    }


    @Override
    public String toString() {
        return "Evenement [idEvenement=" + idEvenement + ", nomEvenement=" + nomEvenement + ", heureDebut=" + heureDebut
                + ", heureFin=" + heureFin + ", lieu=" + lieu + ", description=" + description + ", capaciteMax="
                + capaciteMax + ", nbreInscrits=" + nbreInscrits + ", typeEvenement=" + typeEvenement
                + ", organisateur=" + organisateur + ", statut=" + statut + "]";
    }
}
