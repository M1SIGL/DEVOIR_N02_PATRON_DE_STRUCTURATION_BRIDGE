
// Classe Client
public class Client {
    public static void main(String[] args) {
        Forme rectangleRouge = new Rectangle(new Rouge());
        Forme cercleBleu = new Cercle(new Bleu());

        rectangleRouge.colorier();
        cercleBleu.colorier();
    }
}






