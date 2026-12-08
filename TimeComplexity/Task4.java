
public class Task4 {
    public static void main(String[] args) {

        int[] arr = {0, 25, 0, 40, 15, 0, 30};

        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                arr[j] = arr[i];

                j++;
            }
        }

        while (j < arr.length) {

            arr[j] = 0;

            j++;
        }

        System.out.print("Result: ");

        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i] + " ");
        }
    }
}
