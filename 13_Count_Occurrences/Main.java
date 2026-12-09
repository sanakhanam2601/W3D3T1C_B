import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {2, 5, 2, 8, 2, 10};

        System.out.print("Enter the number to count: ");
        int number = sc.nextInt();

        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                count++;
            }
        }

        System.out.println(number + " appears " + count + " times.");
        sc.close();
    }
}
