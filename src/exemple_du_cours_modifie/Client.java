//Classe Client de la variante
public class Client {
    public static void main(String[] args) {
        Forme f1 = new Triangle(6.0, 4.0, new Vert());
        Forme f2 = new Rectangle(5.0, 3.0, new Bleu());
        Forme f3 = new Cercle(2.5, new Rouge());

        f1.colorier();
        f2.colorier();
        f3.colorier();
    }
}
