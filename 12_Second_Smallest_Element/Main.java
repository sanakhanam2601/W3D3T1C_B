public class Main {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 5, 15};

        int smallest = arr[0];
        int secondSmallest = 0;
        boolean found = false;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr[i];
                found = true;
            } else if (arr[i] > smallest) {
                if (!found || arr[i] < secondSmallest) {
                    secondSmallest = arr[i];
                    found = true;
                }
            }
        }

        if (found) {
            System.out.println("Second smallest distinct element: " + secondSmallest);
        } else {
            System.out.println("Second smallest distinct element does not exist.");
        }
    }
}
