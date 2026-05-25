/*
 *  Calculate Average of Array Elements
	Class: ArrayAverage
	Functions:
	void inputArray(int arr[])
	double findAverage()
	Logic: Use sum ÷ total elements.package day4Array;
 */

package day4Array;

import java.util.Scanner;
public class ArrayAverage 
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
	double findAverage(int arr[])
	{
		for(int i=0; i<arr.length; i++)
		{
			sum = sum+arr[i];
		}
		double avg = sum/arr.length;
		return avg;
	}
	
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = scan.nextInt();

        int arr[] = new int[n];
        ArrayAverage p3 = new ArrayAverage();
        p3.inputArray(arr);
        
        double res = p3.findAverage(arr);
        System.out.println("Average" + res);

	}

}
