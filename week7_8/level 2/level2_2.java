import java.util.Scanner;

public class level2_2 {

    public static int recursiveSum(int n) {
        if (n == 0) {
            return 0;
        }
        return n + recursiveSum(n - 1);
    }

    public static int formulaSum(int n) {
        return n * (n + 1) / 2;
    }

    public static boolean isNatural(int n) {
        return n > 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (!isNatural(n)) {
            System.out.println("Not a natural number");
        } else {
            int recResult = recursiveSum(n);
            int formulaResult = formulaSum(n);

            System.out.println(recResult);
            System.out.println(formulaResult);

            if (recResult == formulaResult) {
                System.out.println("Both results are correct");
            } else {
                System.out.println("Results are different");
            }
        }

        sc.close();
    }
}