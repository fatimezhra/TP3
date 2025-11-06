import java.util.Scanner;

public class EX4 {
    public static class TableauUtil {
        public static void affiche(double[][] t) {
            for (int i = 0; i < t.length; i++) {
                for (int j = 0; j < t[i].length; j++) {
                    System.out.print(t[i][j] + " ");
                }
                System.out.println();
            }
        }

        public static boolean regulier(double[][] t) {
            if (t.length == 0) return true;
            int taille = t[0].length;
            for (int i = 1; i < t.length; i++) {
                if (t[i].length != taille) return false;
            }
            return true;
        }

        public static double[] sommeLignes(double[][] t) {
            double[] s = new double[t.length];
            for (int i = 0; i < t.length; i++) {
                double somme = 0;
                for (int j = 0; j < t[i].length; j++) {
                    somme += t[i][j];
                }
                s[i] = somme;
            }
            return s;
        }

        public static double[][] somme(double[][] t1, double[][] t2) {
            if (!regulier(t1) || !regulier(t2)) return null;
            if (t1.length != t2.length || t1[0].length != t2[0].length) return null;
            double[][] res = new double[t1.length][t1[0].length];
            for (int i = 0; i < t1.length; i++) {
                for (int j = 0; j < t1[i].length; j++) {
                    res[i][j] = t1[i][j] + t2[i][j];
                }
            }
            return res;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[][] t1 = { {1, 2, 3}, {4, 5, 6} };
        double[][] t2 = { {7, 8, 9}, {10, 11, 12} };

        System.out.println("Tableau t1 :");
        TableauUtil.affiche(t1);

        System.out.println("Régulier : " + TableauUtil.regulier(t1));

        double[] s = TableauUtil.sommeLignes(t1);
        System.out.println("Somme des lignes :");
        for (double v : s) System.out.println(v);

        double[][] somme = TableauUtil.somme(t1, t2);
        System.out.println("Somme de t1 et t2 :");
        TableauUtil.affiche(somme);

        input.close();
    }
}
