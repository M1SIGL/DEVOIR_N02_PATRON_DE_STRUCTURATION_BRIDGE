// Abstraction (<<abstract>> Forme)
public abstract class Forme {
    protected Couleur couleur; // Le pont (+couleur)

    public Forme(Couleur couleur) {
        this.couleur = couleur;
    }

    public abstract void colorier();
}
