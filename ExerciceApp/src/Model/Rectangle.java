package Model;

public class Rectangle extends Forme{

public Rectangle(Couleur color){
    super(color);
}

public void colorier(){
    System.out.println("Rectangle filled with ");
    couleur.RemplirCouleur();
}
}
