import java.util.Scanner;

public class EX2{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("Entrez la hauteur du triangle : ");
        int n = input.nextInt();
        
     
        for (int i = 1; i <= n; i++) {
            int nbEtoiles = 2 * i - 1;  
            
            for (int j = 1; j <= nbEtoiles; j++) {
                System.out.print("*");
            }
            System.out.println(); 
        }
        
        input.close();
    }
}
