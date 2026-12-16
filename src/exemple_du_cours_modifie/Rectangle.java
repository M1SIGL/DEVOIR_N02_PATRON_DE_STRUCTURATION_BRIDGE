public class Rectangle extends Forme {
    private double longueur;
    private double largeur;

    public Rectangle(double longueur, double largeur, Couleur couleur) {
        super(couleur);
        this.longueur = longueur;
        this.largeur = largeur;
    }

    @Override
    public double calculerAire() {
        return longueur * largeur;
    }

    @Override
    public void colorier() {
        System.out.println("Rectangle [aire=" + calculerAire() + "] colorié en " + couleur.remplirCouleur());
    }
}
