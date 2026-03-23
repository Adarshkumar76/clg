import java.util.Scanner;

class Loop10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int reversed[] = new int[n];

        for (int i = n; i >= 1; i--) {
            reversed[n - i] = i;
            System.out.print(i + " ");
        }

        System.out.print("\nReversed array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(reversed[i] + " ");
        }
        System.out.println();
    }
}
