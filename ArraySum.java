/*
 * Calculate Sum of Array Elements
	Class: ArraySum
	Functions:
	void inputArray(int arr[])
	int calculateSum()
	Logic: Traverse array and add all values to sum.
 */
package day4Array;

import java.util.Scanner;
public class ArraySum 
{
	int sum=0;
	void  inputArray(int arr[])
	{
		Scanner scan = new Scanner(System.in);
        System.out.println("Enter array elements:");
        for (int i=0; i<arr.length; i++) 
        {
            arr[i] = scan.nextInt();
        }
	}
	int calculateSum(int arr[])
	{
		for(int i=0; i<arr.length; i++)
		{
			sum = sum+arr[i];
		}
		return sum;
	}
	
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = scan.nextInt();

        int arr[] = new int[n];
        ArraySum p2 = new ArraySum();
        p2.inputArray(arr);
        
        int res = p2.calculateSum(arr);
        System.out.println("Sum : " + res);

	}

}
