import java.util.Scanner;

public class GaussianElimination {

    public static int forwardElimination(double[][] data, int n) {
        for(int k = 0; k < n; ++k) {
            int max = k;
            double maxVal = Math.abs(data[k][k]);

            for(int i = k + 1; i < n; ++i) {
                if(Math.abs(data[i][k]) > maxVal) {
                    maxVal = Math.abs(data[i][k]);
                    max = i;
                }
            }

            if(max != k) {
                double[] temp = data[k];
                data[k] = data[max];
                data[max] = temp;
            }

            if(data[k][k] == 0) {
                return k;
            }

            for(int i = k + 1; i < n; ++i) {
                double factor = data[i][k] / data[k][k];
                for(int j = 0; j <= n; ++j) {
                    data[i][j] -= factor * data[k][j];
                }
            }
        }
        return -1;
    }

    public static void backSubstituion(double[][] data, int n, double[] solution) {
        for(int i = n - 1; i >= 0; --i) {
            solution[i] = data[i][n];
            for(int j = i + 1; j < n; ++j) {
                solution[i] -= data[i][j] * solution[j];
            }
            solution[i] /= data[i][i];
        }
    }

    public static void print(double[] solution, int n) {
        System.out.println("Solution: ");
        for(int i = 0; i < n; ++i) {
            System.out.println("x" + (i + 1) + " = " + solution[i]);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the number of equations: ");
        int n = in.nextInt();

        double[][] matrix = new double[n][n + 1];

        for(int i = 0; i < n; ++i) {
            for(int j = 0; j <= n; ++j) {
                System.out.println("mat[" + i + "][" + j + "]: ");
                matrix[i][j] = in.nextDouble();
            }
        }

        for(int i = 0; i < n; ++i) {
            for(int j = 0; j <= n; ++j) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        int singularFlag = forwardElimination(matrix, n);

        if(singularFlag != -1) {
            System.out.println("Singular Matrix detected");
            if(matrix[singularFlag][n] != 0) System.out.println("Inconsistent system");
            else System.out.println("May have infinitely many solutions");
            return;
        }

        double[] solution = new double[n];
        backSubstituion(matrix, n, solution);
        print(solution, n);

        in.close();
    }
}