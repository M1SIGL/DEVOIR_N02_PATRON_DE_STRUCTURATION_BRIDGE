// 3. Abstraction enrichie
public abstract class Forme {
    protected Couleur couleur;

    public Forme(Couleur couleur) {
        this.couleur = couleur;
    }

    public abstract void colorier();
    public abstract double calculerAire();
}
