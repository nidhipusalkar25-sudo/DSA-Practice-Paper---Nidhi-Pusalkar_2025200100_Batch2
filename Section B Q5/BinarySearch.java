/**
 * Program to implement Binary Search.
 * Displays Left, Right, Mid and Value at each step.
 * Prints whether the target is found and the total
 * number of steps taken.
 *
 * @author: Nidhi Pusalkar
 * @UID: 2025200100
 * @Batch: 2
 * @Date: 11/6/2026
 */

public class BinarySearch
{
    public static void main(String[] args)
    {
        int arr[] = {4, 12, 23, 31, 55, 67, 89};
        int target = 12;

        int left = 0;
        int right = arr.length - 1;
        int steps = 0;
        boolean found = false;

        while(left <= right)
        {
            steps++;

            int mid = (left + right) / 2;

            System.out.println("Step " + steps);
            System.out.println("Left = " + left);
            System.out.println("Right = " + right);
            System.out.println("Mid = " + mid);
            System.out.println("Value = " + arr[mid]);
            System.out.println();

            if(arr[mid] == target)
            {
                found = true;
                System.out.println("Found!");
                System.out.println("Target found at index " + mid);
                break;
            }
            else if(target < arr[mid])
            {
                right = mid - 1;
            }
            else
            {
                left = mid + 1;
            }
        }

        if(!found)
        {
            System.out.println("Not Found!");
        }

        System.out.println("Total steps taken = " + steps);
    }
}