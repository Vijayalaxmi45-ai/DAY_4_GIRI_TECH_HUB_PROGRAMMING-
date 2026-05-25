package day4Array;

/*
 * .Copy Array Elements into Another Array
	Class: ArrayCopy
	Functions:
	void inputArray(int arr[])
	int[] copyArray()
	Logic: Loop through source array and store elements into new array.package day4Array;
 */

import java.util.Scanner;

public class ArrayCopy {

	static Scanner scan = new Scanner(System.in);
	void inputArray(int arr[])
	{
        System.out.println("Enter array elements:");
        for (int i=0; i<arr.length; i++) 
        {
            arr[i] = scan.nextInt();
        }
	}
	int[] copyArray(int arr[])
	{
		int copy[] = new int[arr.length];
		for(int i=0; i<arr.length; i++)
		{
			copy[i] = arr[i];
		}
		return copy;
	}

	public static void main(String[] args) {
		System.out.println("Enter array size:");
        int n = scan.nextInt();
        int arr[] = new int[n];

        ArrayCopy p3 = new ArrayCopy();
        p3.inputArray(arr);
        
        int res[] = p3.copyArray(arr);
        System.out.print("Copy Array : ");
        for(int i=0; i<res.length; i++)
        {
        		System.out.print(res[i]+ " ");
        }
        
        
	}


}
