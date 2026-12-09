public class Main {
    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 2, 4, 9, 4};

        System.out.println("Duplicate elements:");

        for (int i = 0; i < arr.length; i++) {
            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        System.out.println(arr[i]);
                        break;
                    }
                }
            }
        }
    }
}
