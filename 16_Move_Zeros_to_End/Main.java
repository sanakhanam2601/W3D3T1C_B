public class Main {
    public static void main(String[] args) {
        int[] arr = {0, 5, 0, 2, 8, 0, 3};
        int position = 0;

        // Move all non-zero elements to the beginning
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[position] = arr[i];
                position++;
            }
        }

        // Fill the remaining positions with zeros
        while (position < arr.length) {
            arr[position] = 0;
            position++;
        }

        System.out.print("Array after moving zeros: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
