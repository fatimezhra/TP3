import java.util.Scanner;

public class EX1     {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("Entrez la valeur de n : ");
        int n = input.nextInt();
        
        double somme = 0.0;
        
        for (int i = 1; i <= n; i++) {
            somme += 1.0 / i;
        }
        
       
        System.out.println("La somme des " + n + " premiers termes de la série harmonique est : " + somme);
        
        input.close();
    }
}
