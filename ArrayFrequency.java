package day4Array;

import java.util.Scanner;

public class ArrayFrequency {

    static Scanner scan = new Scanner(System.in);

    void inputArray(int arr1[]) {
        System.out.println("Enter array elements:");

        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = scan.nextInt();
        }
    }

    void countFrequency(int arr1[]) {

        for (int i = 0; i < arr1.length; i++) {

            int count = 1;
            boolean visited = false;

            for (int k = 0; k < i; k++) {
                if (arr1[i] == arr1[k]) {
                    visited = true;
                    break;
                }
            }

            if (visited) {
                continue;
            }

            for (int j = i + 1; j < arr1.length; j++) {
                if (arr1[i] == arr1[j]) {
                    count++;
                }
            }

            System.out.println(arr1[i] + " occurs " + count + " times");
        }
    }

    public static void main(String[] args) {

        System.out.println("Enter array size:");
        int n = scan.nextInt();

        int arr1[] = new int[n];

        ArrayFrequency p3 = new ArrayFrequency();

        p3.inputArray(arr1);

        p3.countFrequency(arr1);
    }
}