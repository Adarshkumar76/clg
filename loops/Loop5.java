import java.util.Scanner;

class Loop5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int results[] = new int[10];

        for (int i = 1; i <= 10; i++) {
            results[i - 1] = num * i;
            System.out.println(num + " x " + i + " = " + results[i - 1]);
        }

        System.out.print("Stored array: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(results[i] + " ");
        }
        System.out.println();
    }
}
