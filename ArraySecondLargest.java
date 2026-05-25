/*
 * Find Second Largest Element
	Class: ArraySecondLargest
	Functions:
	void inputArray(int arr[])
	int findSecondLargest()
	Logic: First find max, then find element just smaller than max.
 */
package day4Array;

import java.util.Scanner;

public class ArraySecondLargest {

	int max = Integer.MIN_VALUE;
    int secondMax = max;
    void inputArray(int arr[]) 
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter array elements:");
        for (int i=0; i<arr.length; i++) 
        {
            arr[i] = scan.nextInt();
        }
    }
    int findSecondLargest(int arr[]) 
    {
        for (int i=0; i<arr.length; i++)
        {
            if (arr[i] > max) 
            {
            		secondMax = max;
                max = arr[i];
            }
            else if(arr[i]>secondMax && arr[i]!=max)
            {
            		secondMax = arr[i];
            }
        }
        return secondMax;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = scan.nextInt();

        int arr[] = new int[n];
        
        ArraySecondLargest p1 = new ArraySecondLargest();
        p1.inputArray(arr);
        int max = p1.findSecondLargest(arr);
        System.out.println("Second Max : " + max);
        
    }

}
