
public class Task5 {
    public static void main(String[] args) {

        int[] arr = {85, 92, 75, 92, 88, 85, 70};

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > highest) {

                secondHighest = highest;

                highest = arr[i];
            }
            else if (arr[i] < highest &&
                     arr[i] > secondHighest) {

                secondHighest = arr[i];
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {

            System.out.println(
                    "Second Highest Distinct Score Does Not Exist"
            );

        } else {

            System.out.println(
                    "Second Highest Score: " + secondHighest
            );
        }
    }
}
