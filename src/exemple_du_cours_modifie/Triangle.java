// Nouvelle forme ajoutée sans toucher à la hiérarchie Couleur
public class Triangle extends Forme {
    private double base;
    private double hauteur;

    public Triangle(double base, double hauteur, Vert couleur) {
        super(couleur);
        this.base = base;
        this.hauteur = hauteur;
    }

    @Override
    public double calculerAire() {
        return (base * hauteur) / 2.0;
    }

    @Override
    public void colorier() {
        System.out.println("Triangle [aire=" + calculerAire() + "] colorié en " + couleur.remplirCouleur());
    }
}