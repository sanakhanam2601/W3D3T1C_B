public class Main {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 20, 15};

        int largest = arr[0];
        int secondLargest = 0;
        boolean found = false;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
                found = true;
            } else if (arr[i] < largest) {
                if (!found || arr[i] > secondLargest) {
                    secondLargest = arr[i];
                    found = true;
                }
            }
        }

        if (found) {
            System.out.println("Second largest distinct element: " + secondLargest);
        } else {
            System.out.println("Second largest distinct element does not exist.");
        }
    }
}
