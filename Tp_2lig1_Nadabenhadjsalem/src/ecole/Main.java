
package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant( "Ali", "Ahmed", "ali@gmail.com", "E001" );
        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e1.ajouterNote(13);

        Etudiant e2 = new Etudiant( "Sara", "Amira", "sara@gmail.com", "E002");
        e2.ajouterNote(12);
        e2.ajouterNote(14);

        Enseignant ens1 = new Enseignant("Mohamed", "Sami", "sami@gmail.com", "Java", 20);
        Enseignant ens2 = new Enseignant("Nour", "Salma", "salma@gmail.com", "Base de donnees", 15);

        Personne[] personnes = {e1, e2, ens1, ens2};
        for (int i = 0; i < personnes.length; i++) {
            System.out.println("");
            personnes[i].afficherInfos();
        }
    
        Cours c1 = new Cours("Java", 20);
        c1.afficherCours();}
}
