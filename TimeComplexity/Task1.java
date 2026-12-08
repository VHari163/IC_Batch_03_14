package TimeComplexity;
public class Task1 {
    public static void main(String[] args) {

        int[] arr = {101, 105, 110, 115, 120, 125, 130};

        int target = 120;

        int low = 0;
        int high = arr.length - 1;

        boolean found = false;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {

                System.out.println("Patient ID Found!");
                System.out.println("Index: " + mid);

                found = true;
                break;
            }
            else if (arr[mid] < target) {

                low = mid + 1;
            }
            else {

                high = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Patient ID Not Found!");
        }
    }
}
