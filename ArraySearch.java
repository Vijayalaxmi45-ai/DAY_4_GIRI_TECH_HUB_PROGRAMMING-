/*
 * Search an Element in Array
	Class: ArraySearch
	Functions:
	void inputArray(int arr[])
	boolean searchElement(int key)
	Logic: Traverse array, check if key matches any element.

 */
package day4Array;

import java.util.Scanner;

public class ArraySearch 
{
	static Scanner scan = new Scanner(System.in);
	void  inputArray(int arr[])
	{
        System.out.println("Enter array elements:");
        for (int i=0; i<arr.length; i++) 
        {
            arr[i] = scan.nextInt();
        }
	}
	boolean searchElement(int key,int arr[])
	{
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]==key)
			{
				return true;
			}
		}
		return false;
	}
	public static void main(String[] args) 
	{
		System.out.println("Enter array size:");
        int n = scan.nextInt();

        int arr[] = new int[n];
        ArraySearch p3 = new ArraySearch();
        p3.inputArray(arr);
        
        System.out.println("Enter elements to search:");
        int key = scan.nextInt();
        boolean res =  p3.searchElement(key, arr);
        System.out.println(res);

	}

}
