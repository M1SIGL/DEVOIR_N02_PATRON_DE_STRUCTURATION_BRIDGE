// RefinedAbstraction A
public class Rectangle extends Forme {
    public Rectangle(Couleur couleur) {
        super(couleur);
    }

    @Override
    public void colorier() {
        System.out.print("Coloriage du Rectangle -> ");
        couleur.remplirCouleur();
    }
}
