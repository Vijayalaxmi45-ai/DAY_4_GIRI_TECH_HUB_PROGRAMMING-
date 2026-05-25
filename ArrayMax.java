/*
 * Find Maximum Element in Array
Class: ArrayMax
Functions:
void inputArray(int arr[]) → take array input
int findMax() → display maximum element
int findMin() → display minimum element
Logic: Loop through array, compare each element, store max.
 */
package day4Array;

import java.util.Scanner;

public class ArrayMax {

    int max = Integer.MIN_VALUE;
    int min = Integer.MAX_VALUE;
    void inputArray(int arr[]) 
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter array elements:");
        for (int i=0; i<arr.length; i++) 
        {
            arr[i] = scan.nextInt();
        }
    }
    int findMax(int arr[]) 
    {
        for (int i=0; i<arr.length; i++)
        {
            if (arr[i] > max) 
            {
                max = arr[i];
            }
        }
        return max;
    }

    int findMin(int arr[]) {

        for (int i=0; i<arr.length; i++)
        {
            if (arr[i]<min) 
            {
                min = arr[i];
            }
        }

        return min;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = scan.nextInt();

        int arr[] = new int[n];
        
        ArrayMax p1 = new ArrayMax();
        p1.inputArray(arr);
        int max = p1.findMax(arr);
        System.out.println("Max : " + max);
        int min = p1.findMin(arr);
        System.out.println("Min : " + min);
    }
}