public class Main {
    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 2, 4, 9, 7};
        int[] unique = new int[arr.length];
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (arr[i] == unique[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                unique[count] = arr[i];
                count++;
            }
        }

        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < count; i++) {
            System.out.print(unique[i] + " ");
        }
    }
}
