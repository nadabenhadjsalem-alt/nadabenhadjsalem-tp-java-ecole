package ecole;

public class Cours {

    private String nomCours;
    private int nbHeures;

    public Cours(String nomCours, int nbHeures) {
        this.nomCours = nomCours;
        this.nbHeures = nbHeures;}

    public String getNomCours() {
        return nomCours;}

    public int getNbHeures() {
        return nbHeures;}

    public void afficherCours() {
        System.out.println("Cours : " + nomCours);
        System.out.println("Nombre d'heures : " + nbHeures);}
}