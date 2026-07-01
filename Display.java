import java.util.Scanner;

public class Display {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter y: ");
        int y = sc.nextInt();

        System.out.println("Numbers between " + x + " and " + y + ":");

        for (int i = x; i <= y; i++) {
            System.out.print(i + " ");
        }

        sc.close();
    }
}