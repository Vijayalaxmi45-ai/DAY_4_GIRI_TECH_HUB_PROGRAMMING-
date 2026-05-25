/*
 * Merge Two Arrays
	Class: ArrayMerge
	Functions:
	void inputArray(int arr1[], int arr2[])
	int[] mergeArrays()
	Logic: Create new array of size arr1.length + arr2.length and copy both arrays into it.
 */
package day4Array;

import java.util.Scanner;

public class ArrayMerge {

	static Scanner scan = new Scanner(System.in);
	void inputArray(int arr1[],int arr2[])
	{
        System.out.println("Enter array elements:");
        for (int i=0; i<arr1.length; i++) 
        {
            arr1[i] = scan.nextInt();
        }
        System.out.println("Enter array elements:");
        for (int i=0; i<arr2.length; i++) 
        {
            arr2[i] = scan.nextInt();
        }
	}
	int[] mergeArrays(int arr1[] , int arr2[])
	{
		int merge[] = new int[arr1.length+arr2.length];
		for(int i=0; i<arr1.length; i++)
		{
			merge[i] = arr1[i];
		}
		for(int i=0; i<arr2.length; i++)
		{
			merge[arr1.length+i] = arr1[i];
		}
		return merge;
	}

	public static void main(String[] args) {
		System.out.println("Enter array size:");
        int n = scan.nextInt();
        int arr1[] = new int[n];
        
        System.out.println("Enter array size:");
        int n2 = scan.nextInt();
        int arr2[] = new int[n2];
        
        ArrayMerge p3 = new ArrayMerge();
        p3.inputArray(arr1, arr2);
        
        int res[] = p3.mergeArrays(arr1,arr2);
        System.out.print("Merge Array : ");
        for(int i=0; i<res.length; i++)
        {
        		System.out.print(res[i]+ " ");
        }
        
        
	}


}
