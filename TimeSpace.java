import java.util.Scanner;

public class Timeandspace {

    public static int recursiveArraySum(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + recursiveArraySum(arr, index + 1);
    }

    public static void printNToOne(int n) {
        if (n < 1) {
            return;
        }
        System.out.print(n + " ");
        printNToOne(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Print a given number and its square
        System.out.println("Enter a number : ");
        int num = sc.nextInt();
        System.out.println("Entered number : " + num);
        System.out.println("Square of the given number : " + (num * num));

        // 2. Sum of two numbers
        System.out.print("Enter a num :");
        int a = sc.nextInt();
        System.out.print("Enter a num :");
        int b = sc.nextInt();
        int c = a + b;
        System.out.println("Addition : " + c);

        // 3. Check positive, negative, or zero
        System.out.print("Enter a num :");
        int n = sc.nextInt();
        if (n > 0) {
            System.out.println("+ve");
        } else if (n < 0) {
            System.out.println("-ve");
        } else {
            System.out.println("Zero");
        }

        // 4. Print numbers from 1 to N
        System.out.println("Enter a number :");
        int end = sc.nextInt();
        for (int i = 1; i <= end; i++) {
            System.out.println(i);
        }

        // 5. Sum of numbers from 1 to N
        System.out.println("Enter a number :");
        int sumend = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= sumend; i++) {
            sum += i;
        }
        System.out.println(sum);

        // 6. Even numbers between 1 and N
        System.out.println("Enter a number :");
        int even = sc.nextInt();
        for (int i = 1; i <= even; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        // 7. Count number of digits in a given number
        System.out.println("Enter a number :");
        int number = sc.nextInt();
        int tempNumber = Math.abs(number);
        int count = 0;
        if (tempNumber == 0) {
            count = 1;
        } else {
            while (tempNumber > 0) {
                tempNumber = tempNumber / 10;
                count++;
            }
        }
        System.out.println("Count : " + count);

        // 8. Product of digits of a number
        System.out.println("Enter a number :");
        int nu = Math.abs(sc.nextInt());
        int product = (nu == 0) ? 0 : 1;
        while (nu > 0) {
            int digit = nu % 10;
            product *= digit;
            nu = nu / 10;
        }
        System.out.println("Product of digits : " + product);

        // 9. Largest digit in a given number
        System.out.println("Enter a number :");
        int numb = Math.abs(sc.nextInt());
        int largest = 0;
        while (numb > 0) {
            int digit = numb % 10;
            if (digit > largest) {
                largest = digit;
            }
            numb = numb / 10;
        }
        System.out.println("Largest : " + largest);

        // 10. Reverse a given number
        System.out.println("Enter a number :");
        int original = sc.nextInt();
        int sign = original < 0 ? -1 : 1;
        int absOriginal = Math.abs(original);
        int reversed = 0;
        while (absOriginal > 0) {
            int digit = absOriginal % 10;
            reversed = reversed * 10 + digit;
            absOriginal = absOriginal / 10;
        }
        reversed *= sign;
        System.out.println("Reversed : " + reversed);

        // 11. Print array elements in reverse order
        int arr[] = { 10, 20, 30, 40, 50, 60, 70 };
        int len = arr.length - 1;
        for (int i = len; i >= 0; i--) {
            System.out.println(arr[i]);
        }

        // 12. Average of array elements
        int add = 0;
        for (int i = len; i >= 0; i--) {
            add += arr[i];
        }
        double avg = (double) add / arr.length;
        System.out.println("Average : " + avg);

        // 13. Count elements greater than a given number
        System.out.println("Enter a number :");
        int given = sc.nextInt();
        int greater = 0;
        for (int i = 0; i <= len; i++) {
            if (arr[i] > given) {
                greater++;
            }
        }
        System.out.println("Count of numbers greater than a given number : " + greater);

        // 14. Smallest element in an array
        int smallest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        System.out.println("Smallest : " + smallest);

        // 15. Check whether all elements in an array are positive
        boolean positive = true;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] <= 0) {
                positive = false;
                break;
            }
        }
        if (positive) {
            System.out.println("All elements in array are positive");
        } else {
            System.out.println("Not all elements in array are positive");
        }

        // 16. All possible pairs from two arrays
        int a1[] = { 10, 20, 30, 40, 50, 60, 70 };
        int b1[] = { 34, 54, 33, 4, 34, 45, 4 };
        for (int i = 0; i < a1.length; i++) {
            for (int j = 0; j < b1.length; j++) {
                System.out.println("(" + a1[i] + "," + b1[j] + ")");
            }
        }

        // 17. Square pattern of N rows and N columns using stars
        System.out.print("Enter N for star square: ");
        int starN = sc.nextInt();
        for (int i = 0; i < starN; i++) {
            for (int j = 0; j < starN; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 18. Count pairs in array whose sum equals target
        System.out.println("Enter a number : ");
        int givennum = sc.nextInt();
        int paircount = 0;
        for (int i = 0; i < a1.length; i++) {
            for (int j = i + 1; j < a1.length; j++) {
                if (a1[i] + a1[j] == givennum) {
                    paircount++;
                }
            }
        }
        System.out.println("Count of array pairs whose sum equals target : " + paircount);

        // 19. Number pattern for N rows
        System.out.println("Enter a number : ");
        int rows = sc.nextInt();
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        // 20. Compare every element with every other element and print matching elements
        for (int i = 0; i < a1.length; i++) {
            for (int j = i + 1; j < a1.length; j++) {
                if (a1[i] == a1[j]) {
                    System.out.println(a1[i]);
                }
            }
        }

        // 21. Print powers of 2 until value exceeds N
        System.out.print("Enter N : ");
        int power = sc.nextInt();
        int twopower = 1;
        while (twopower <= power) {
            System.out.println(twopower);
            if (twopower > Integer.MAX_VALUE / 2) {
                break;
            }
            twopower = twopower * 2;
        }

        // 22. Number of times a given number can be divided by 5 until it becomes zero
        System.out.print("Enter a number : ");
        int diviser = Math.abs(sc.nextInt());
        int divisorcount = 0;
        while (diviser > 0) {
            diviser = diviser / 5;
            divisorcount++;
        }
        System.out.println("Divided by 5 " + divisorcount + " times until zero");

        // 23. Sum of digits by repeatedly dividing by 10
        System.out.print("Enter a number: ");
        int var = Math.abs(sc.nextInt());
        int sum1 = 0;
        while (var > 0) {
            int digit = var % 10;
            sum1 = sum1 + digit;
            var = var / 10;
        }
        System.out.println("Sum of digits: " + sum1);

        // 24. Check whether a number is a power of 2
        System.out.print("Enter a number: ");
        int nm = sc.nextInt();
        int poer = 1;
        boolean isPower = false;
        while (poer <= nm) {
            if (poer == nm) {
                isPower = true;
                break;
            }
            if (poer > Integer.MAX_VALUE / 2) {
                break;
            }
            poer = poer * 2;
        }
        if (isPower) {
            System.out.println("It is a power of 2");
        } else {
            System.out.println("It is not a power of 2");
        }

        // 25. Largest power of 2 less than or equal to N
        System.out.print("Enter N: ");
        int n4 = sc.nextInt();
        int powr = 1;
        if (n4 < 1) {
            System.out.println("No positive power of 2 exists");
        } else {
            while (powr <= n4 / 2) {
                powr = powr * 2;
            }
            System.out.println("Largest power of 2: " + powr);
        }

        // 26. Create an array of N elements and store numbers from 1 to N
        System.out.print("Enter N for array (1 to N): ");
        int n26 = sc.nextInt();
        int[] arr26 = new int[Math.max(0, n26)];
        for (int i = 0; i < arr26.length; i++) {
            arr26[i] = i + 1;
        }
        for (int i = 0; i < arr26.length; i++) {
            System.out.print(arr26[i] + " ");
        }
        System.out.println();

        // 27. Copy all elements from one array into another array
        int[] copyArr = new int[arr26.length];
        for (int i = 0; i < arr26.length; i++) {
            copyArr[i] = arr26[i];
        }
        for (int i = 0; i < copyArr.length; i++) {
            System.out.print(copyArr[i] + " ");
        }
        System.out.println();

        // 28. Sum of array elements using recursion
        int recSum = recursiveArraySum(arr26, 0);
        System.out.println("Recursive sum: " + recSum);

        // 29. Print numbers from N to 1 using recursion
        System.out.print("Enter N for countdown (N to 1): ");
        int n29 = sc.nextInt();
        printNToOne(n29);
        System.out.println();

        // 30. Generate an N x N matrix and print all its elements
        System.out.print("Enter N for matrix: ");
        int n30 = sc.nextInt();
        int size30 = Math.max(0, n30);
        int[][] matrix = new int[size30][size30];
        int val = 1;
        for (int i = 0; i < size30; i++) {
            for (int j = 0; j < size30; j++) {
                matrix[i][j] = val++;
            }
        }
        for (int i = 0; i < size30; i++) {
            for (int j = 0; j < size30; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
