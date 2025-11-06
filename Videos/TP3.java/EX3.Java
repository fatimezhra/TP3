import java.util.Scanner;

public class EX3{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
       
        System.out.print("Combien de valeurs : ");
        int n = input.nextInt();
        
        int[] carres = new int[n]; 
        int nombreImpair = 1;      
        
        
        for (int i = 0; i < n; i++) {
            carres[i] = nombreImpair * nombreImpair;
            System.out.println(nombreImpair + " a pour carre " + carres[i]);
            nombreImpair += 2; 
        }
        
        input.close();
    }
}
