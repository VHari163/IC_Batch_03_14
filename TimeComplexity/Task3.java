
import java.util.HashMap;

public class Task3 {
    public static void main(String[] args) {

        int[] arr = {10, 20, 35, 40, 50};

        int target = 60;

        HashMap<Integer, Integer> map = new HashMap<>();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            int required = target - arr[i];

            if (map.containsKey(required)) {

                System.out.println("Matching Transactions Found!");

                System.out.println("First Value: " + required);
                System.out.println("Second Value: " + arr[i]);

                System.out.println(
                        "Indices: " + map.get(required) + ", " + i
                );

                found = true;
                break;
            }

            map.put(arr[i], i);
        }

        if (!found) {
            System.out.println("No matching transactions");
        }
    }
}
