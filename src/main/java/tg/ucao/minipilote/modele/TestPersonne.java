package tg.ucao.minipilote.modele;

public class TestPersonne {
    public static void main(String[] args) {
        Personne p = new Collaborateur("C001", "Mensah", "Ama",
                "ama@numeria.tg", "Cheffe de projet", 40);

        System.out.println(p.getNomComplet());
        System.out.println(p.description());
    }
}