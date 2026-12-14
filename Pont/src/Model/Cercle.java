package Model;

public class Cercle extends Forme{

    public Cercle(Couleur color){
        super(color);
    }

    public void colorier(){
        System.out.println("Cercle filled with ");
        couleur.RemplirCouleur();
    }
}
