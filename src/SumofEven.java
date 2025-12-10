import java.util.Scanner;

public class SumofEven {
    Scanner sc = new Scanner(System.in);
    int N;

    public void sumEven() {
        int sum = 0;
        System.out.println("Enter the number upto which the sum of even numbers has to be found: ");
        N = sc.nextInt();
        for (int i = 0; i < N; i++) {
            sum = sum + i;
            i++;
            System.out.println(sum);

        }
        System.out.println();
    }
}