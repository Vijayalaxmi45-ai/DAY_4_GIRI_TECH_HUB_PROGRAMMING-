/*
 * Q6. Reverse the Array
	Class: ArrayReverse
	Functions:
	void inputArray(int arr[])
	void reverseArray()
 */
package day4Array;

import java.util.Scanner;

public class ArrayReverse {
	
	static Scanner scan = new Scanner(System.in);
	void inputArray(int arr[])
	{
        System.out.println("Enter array elements:");
        for (int i = 0; i < arr.length; i++) 
        {
            arr[i] = scan.nextInt();
        }
	}

	void reverseArray(int arr[])
	{
		int start = 0;
		int end = arr.length - 1;
		while(start < end)
		{
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;

			start++;
			end--;
		}

		System.out.println("Reverse Array is:");
		for(int i = 0; i < arr.length; i++)
		{
			System.out.print(arr[i] + " ");
		}
	}

	public static void main(String[] args) {
		
		System.out.println("Enter array size:");
        int n = scan.nextInt();
        int arr[] = new int[n];

        ArrayReverse p3 = new ArrayReverse();
        p3.inputArray(arr);
        p3.reverseArray(arr);
	}
}