
// RefinedAbstraction B
public class Cercle extends Forme {
    public Cercle(Couleur couleur) {
        super(couleur);
    }

    @Override
    public void colorier() {
        System.out.print("Coloriage du Cercle -> ");
        couleur.remplirCouleur();
    }
}
