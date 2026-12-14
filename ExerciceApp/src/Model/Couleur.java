package Model;

public interface Couleur {

    public void RemplirCouleur();

    public class CouleurBleu implements Couleur{
        public void RemplirCouleur(){
            System.out.println("Blue color \n");
        }
    }

    public class CouleurRouge implements Couleur{
        public void RemplirCouleur(){
            System.out.println("Red color \n");
        }
    }

public class CouleurVert implements Couleur{
        public void RemplirCouleur(){
            System.out.println("Vert color \n");
        }
    }
}
