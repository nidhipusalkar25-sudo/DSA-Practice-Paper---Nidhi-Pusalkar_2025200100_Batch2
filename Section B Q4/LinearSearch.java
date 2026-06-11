/**
 * This program performs a Linear Search on an array.
 * It searches for a given target element, displays each step
 * of the search process, and prints whether the element is found.
 * If found, it displays the index position and the total number
 * of steps taken.
 * @author: Nidhi Pusalkar
 * @UID: 2025200100
 * @Batch: 2
 * @Date: 11/6/2026
 */
public class LinearSearch
{
    public static void main(String[] args)
    {
        int arr[] = {23, 67, 4, 89, 31, 55, 12};
        int target = 89;

        int steps = 0;
        boolean found = false;

        for(int i = 0; i < arr.length; i++)
        {
            steps++;

            System.out.println("Step " + steps +
                               ": Checking index " + i +
                               " -> Value = " + arr[i]);

            if(arr[i] == target)
            {
                found = true;

                System.out.println("\nFound!");
                System.out.println("Target " + target +
                                   " found at index " + i);
                System.out.println("Total steps taken = " + steps);

                break;
            }
        }

        if(!found)
        {
            System.out.println("\nNot Found!");
            System.out.println("Total steps taken = " + steps);
        }
    }
}