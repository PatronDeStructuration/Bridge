package Model;

public class Carre extends Forme{

    public Carre(Couleur color){
        super(color);
    }

    public void colorier(){
        System.out.println("Carre filled with ");
        couleur.RemplirCouleur();
    }

}
