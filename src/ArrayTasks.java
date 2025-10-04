import java.util.*;

public class ArrayTasks {
    public static void main(String[] args) {
        int[] myList = {2, 5, 8, 3, 4, 6, 10, 15, 20, 1, 11};

//Task 1 -Identify the index of a given value.
        System.out.print("Enter an element from the array: ");
        Scanner input = new Scanner(System.in);
        int element = input.nextInt();

        for (int i = 0; i < myList.length; i++)
            if (myList[i] == element)
                System.out.println("The index of the element " + element + " is " + i);

// Task 2 - Swap two values in an array
        System.out.print("We are swapping two elements from the given array.");
        System.out.print("Enter the first element to swap: ");
        Scanner number = new Scanner(System.in);
        int swapNum1 = number.nextInt();
        System.out.print("Enter the second element to swap: ");
        int swapNum2 = number.nextInt();

        for (int i = 0; i < myList.length; i++) {
            if (myList[i] == swapNum1) {
                for (int j = 0; j < myList.length; j++) {
                    if (myList[j] == swapNum2) {
                        int temp = myList[i];
                        myList[i] = myList[j];
                        myList[j] = temp;
                        break;
                    }
                }
                break;
            }
        }
        System.out.println("The swapped list is: " + Arrays.toString(myList));

// Task 3a- Sort an array in ascending order.
        Arrays.sort(myList);
        System.out.println("The array in ascending order of the array is: " + Arrays.toString(myList));

// Task 3b - Sort an array in descending order.
        Integer[] myNewList = {2, 5, 8, 3, 4, 6, 10, 15, 20, 1, 11};
        Arrays.sort(myNewList, Collections.reverseOrder());
        System.out.println("The array in descending order of the array is: " + Arrays.toString(myNewList));

// Task 4 - Linear search
        System.out.print("Enter number to search: ");
        int value = input.nextInt();
        int indexOfValue = -1;

        for (int i = 0; i < myList.length; i++) {
            if (myList[i] == value) {
                indexOfValue = i;
                break;
            }
        }
        if (indexOfValue != -1) {
            System.out.println("The number is found at index: " + indexOfValue);
        } else {
            System.out.println("The number is not found");
        }

//  Task 5 - Binary search
        Arrays.sort(myList);
        int low = 0;
        int high = myList.length - 1;
        int index = -1;
        System.out.print("Enter number to search: ");
        int target = input.nextInt();

        while (low <= high) {
            int middle = (low + high) / 2;
            if (myList[middle] == target) {
                index = middle;
                break;

            } else if (myList[middle] < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }

        if (index != -1) {
            System.out.println("Element " + target + " found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
