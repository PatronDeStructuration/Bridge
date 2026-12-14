import Model.Carre;
import Model.Cercle;
import Model.Couleur.CouleurBleu;
import Model.Couleur.CouleurRouge;
import Model.Couleur.CouleurVert;
import Model.Forme;
import Model.Rectangle;

public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");
        
         Forme S1 = new Rectangle(new CouleurRouge());
        S1.colorier();

        Forme C1 = new Cercle(new CouleurBleu());
        C1.colorier();

        Forme Z1 = new Carre(new CouleurVert());
        Z1.colorier();

        Forme S2 = new Rectangle(new CouleurRouge());
        S2.colorier();

        Forme C2 = new Cercle(new CouleurBleu());
        C2.colorier();

         Forme Z2 = new Carre(new CouleurVert());
        Z2.colorier();

        C1=C2;
        C1.colorier();
    }
}
