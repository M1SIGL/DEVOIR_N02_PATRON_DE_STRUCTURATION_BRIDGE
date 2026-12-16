public class Cercle extends Forme {
    private double rayon;

    public Cercle(double rayon, Couleur couleur) {
        super(couleur);
        this.rayon = rayon;
    }

    @Override
    public double calculerAire() {
        return Math.PI * rayon * rayon;
    }

    @Override
    public void colorier() {
        System.out.printf("Cercle [aire=%.2f] colorié en %s%n", calculerAire(), couleur.remplirCouleur());
    }
}