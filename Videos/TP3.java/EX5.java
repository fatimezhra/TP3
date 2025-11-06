import java.util.Scanner;

public class EX5{

   
    public static void rotate90ClockwiseInPlace(int[][] A) {
        int N = A.length;

        
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                int temp = A[i][j];
                A[i][j] = A[j][i];
                A[j][i] = temp;
            }
        }

       
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N / 2; j++) {
                int temp = A[i][j];
                A[i][j] = A[i][N - 1 - j];
                A[i][N - 1 - j] = temp;
            }
        }
    }

   
    public static void rotate90CounterClockwiseInPlace(int[][] A) {
        int N = A.length;

        
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                int temp = A[i][j];
                A[i][j] = A[j][i];
                A[j][i] = temp;
            }
        }

      
        for (int j = 0; j < N; j++) {
            for (int i = 0; i < N / 2; i++) {
                int temp = A[i][j];
                A[i][j] = A[N - 1 - i][j];
                A[N - 1 - i][j] = temp;
            }
        }
    }

    
    public static void rotate180InPlace(int[][] A) {
        int N = A.length;
        for (int i = 0; i < N / 2; i++) {
            for (int j = 0; j < N; j++) {
                int temp = A[i][j];
                A[i][j] = A[N - 1 - i][N - 1 - j];
                A[N - 1 - i][N - 1 - j] = temp;
            }
        }
       
        if (N % 2 != 0) {
            int mid = N / 2;
            for (int j = 0; j < N / 2; j++) {
                int temp = A[mid][j];
                A[mid][j] = A[mid][N - 1 - j];
                A[mid][N - 1 - j] = temp;
            }
        }
    }

   
    public static void afficher(int[][] A) {
        for (int[] ligne : A) {
            for (int val : ligne) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int N = input.nextInt();

        int[][] A = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                A[i][j] = input.nextInt();
            }
        }

        rotate90ClockwiseInPlace(A);
        afficher(A);

        input.close();
    }
}
