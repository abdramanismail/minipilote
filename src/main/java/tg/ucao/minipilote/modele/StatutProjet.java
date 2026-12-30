package tg.ucao.minipilote.modele;

public enum StatutProjet {
    BROUILLON, ACTIF, SUSPENDU, CLOTURE, ABANDONNE;

    // R6 : transitions autorisées d'un projet
    public boolean peutPasserA(StatutProjet cible) {
        return switch (this) {
            case BROUILLON -> cible == ACTIF || cible == ABANDONNE;
            case ACTIF -> cible == SUSPENDU || cible == CLOTURE || cible == ABANDONNE;
            case SUSPENDU -> cible == ACTIF || cible == ABANDONNE;
            case CLOTURE, ABANDONNE -> false;
        };
    }
}