package tg.ucao.minipilote.modele;

public enum StatutTache {
    A_FAIRE, EN_COURS, EN_REVUE, TERMINEE, ANNULEE;

    // R8 : transitions autorisées d'une tâche
    public boolean peutPasserA(StatutTache cible) {
    	return switch (this) {
           case A_FAIRE -> cible == EN_COURS || cible == ANNULEE;
           case EN_COURS -> cible == EN_REVUE || cible == ANNULEE;
           case EN_REVUE -> cible == TERMINEE || cible == EN_COURS || cible == ANNULEE;
           case TERMINEE, ANNULEE -> false;
    
        };
    }
}