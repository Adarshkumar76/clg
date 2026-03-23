import java.util.Scanner;

class Loop2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {
            if (i % 7 == 0) {
                System.out.println("\nStopped at " + i + " (divisible by 7)");
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
