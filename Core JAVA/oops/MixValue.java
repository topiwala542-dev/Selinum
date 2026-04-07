package com.oops;

public class MixValue 
{
	public static void main(String[] args) {
		
	}
	public class MaxInArray {
	    public static void main(String[] args) {
	        int[] arr = {10, 25, 5, 78, 30};

	        int max = arr[0]; // assume first element is max

	        for (int i = 1; i < arr.length; i++) {
	            if (arr[i] > max) {
	                max = arr[i];
	            }
	        }

	        System.out.println("Maximum value is: " + max);
	    }
	}
}
