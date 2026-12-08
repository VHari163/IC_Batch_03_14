
import java.util.HashSet;

public class Task2 {
    public static void main(String[] args) {

        int[] arr = {101, 102, 103, 104, 102, 105, 103, 106};

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            if (!set.add(arr[i])) {

                duplicates.add(arr[i]);
            }
        }

        if (duplicates.isEmpty()) {

            System.out.println("No Duplicate Order IDs Found!");

        } else {

            System.out.println("Duplicate Order IDs:");

            for (int id : duplicates) {
                System.out.println(id);
            }
        }
    }
}
