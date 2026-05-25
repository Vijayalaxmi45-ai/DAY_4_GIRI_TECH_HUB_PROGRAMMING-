/*
 * Sort Array in Ascending Order
	Class: ArraySort
	Functions:
	void inputArray(int arr[])
	void sortArray()
	Logic: Use Bubble Sort / Selection Sort.
 */
package day4Array;

import java.util.Scanner;

public class ArraySort {

	static Scanner scan = new Scanner(System.in);
	void inputArray(int arr[])
	{
        System.out.println("Enter array elements:");
        for (int i=0; i<arr.length; i++) 
        {
            arr[i] = scan.nextInt();
        }
	}

	void sortArray(int arr[])
	{
		int temp = 0;
		for(int i=0; i<arr.length; i++)
		{
			for(int j = i+1; j<arr.length; j++)
			{
				if(arr[i]>arr[j])
				{
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}

		System.out.println("Sorted Array is:");
		for(int i=0; i<arr.length; i++)
		{
			System.out.print(arr[i] + " ");
		}
	}

	public static void main(String[] args) {
		System.out.println("Enter array size:");
        int n = scan.nextInt();
        int arr[] = new int[n];

        ArraySort p3 = new ArraySort();
        p3.inputArray(arr);
        p3.sortArray(arr);
	}

}
