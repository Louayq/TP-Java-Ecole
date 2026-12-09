package ecole;

public class Main {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Ben Ali", "Ahmed", "ahmed@gmail.com", "E001");
        e1.ajouterNote(12);
        e1.ajouterNote(15);

        Etudiant e2 = new Etudiant("Trabelsi", "Sarra", "sarra@gmail.com", "E002");
        e2.ajouterNote(14);
        e2.ajouterNote(18);

        Enseignant p1 = new Enseignant("Gharbi", "Karim", "karim@gmail.com", "Java", 40);
        Enseignant p2 = new Enseignant("Jlassi", "Salma", "salma@gmail.com", "Bases de données", 35);

        Personne[] personnes = { e1, e2, p1, p2 };

        for (int i = 0; i < personnes.length; i++) {
            personnes[i].afficherInfos();
            System.out.println("-----------------");
        }
    }
}