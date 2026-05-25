package day4Array;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayPalindorme {
	static Scanner scan = new Scanner(System.in);
	public static void main(String[] args) {
		
		System.out.println("Enter array size:");
        int n = scan.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < arr.length; i++) 
        {
            arr[i] = scan.nextInt();
        }
        int copy[] = arr.clone();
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

		 if(Arrays.equals(arr, copy))
	     {
     		System.out.println("Array is Palidrome");
	     }
		 else
		 {
			 System.out.println("Array is not Palidrome");
		 }
	}
}

