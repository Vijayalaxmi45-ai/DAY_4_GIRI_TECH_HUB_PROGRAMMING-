/*
 * Count Even and Odd Numbers
	Class: ArrayEvenOdd
	Functions:
	void inputArray(int arr[])
	int countEven()
	int countOdd()
	Logic: Use % 2 == 0 check.
 */
package day4Array;

import java.util.Scanner;

public class ArrayEvenOdd {

	static Scanner scan = new Scanner(System.in);
	void  inputArray(int arr[])
	{
        System.out.println("Enter array elements:");
        for (int i=0; i<arr.length; i++) 
        {
            arr[i] = scan.nextInt();
        }
	}
	int countEven=0;
	int countOdd = 0;
	int countEven(int arr[])
	{
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]%2==0)
			{
				countEven++;
			}
		}
		return countEven;
	}
	int countOdd(int arr[])
	{
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]%2!=0)
			{
				countOdd++;
			}
		}
		return countOdd;
	}
	
	public static void main(String[] args) {
		System.out.println("Enter array size:");
        int n = scan.nextInt();

        int arr[] = new int[n];
        ArrayEvenOdd p3 = new ArrayEvenOdd();
        p3.inputArray(arr);
       
        int  even =  p3.countEven(arr);
        int odd = p3.countOdd(arr);
        System.out.println("Total Even Number " +even);
        System.out.println("Total Odd Number " +odd);
	}

}
