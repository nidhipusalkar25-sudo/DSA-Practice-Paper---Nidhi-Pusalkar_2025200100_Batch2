/**
 * Program to implement Bubble Sort.
 * Displays the array before sorting,
 * after every swap, total swaps,
 * and the final sorted array.
 *
 * @author: Nidhi Pusalkar
 * @UID: 2025200100
 * @Batch: 2
 * @Date: 11/6/2026
 */

public class BubbleSort
{
    public static void main(String[] args)
    {
        int arr[] = {64, 25, 12, 22, 11};
        int swaps = 0;

        System.out.print("Array before sorting: ");
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        for(int i = 0; i < arr.length - 1; i++)
        {
            for(int j = 0; j < arr.length - 1 - i; j++)
            {
                if(arr[j] > arr[j + 1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;

                    System.out.print("After Swap " + swaps + ": ");
                    for(int k = 0; k < arr.length; k++)
                    {
                        System.out.print(arr[k] + " ");
                    }
                    System.out.println();
                }
            }
        }

        System.out.println("Total Swaps = " + swaps);

        System.out.print("Final Sorted Array: ");
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}