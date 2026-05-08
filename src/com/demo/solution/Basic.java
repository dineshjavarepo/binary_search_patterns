package com.demo.solution;

public class Basic {

	public static void findElement(int k) {
		int[] arr = {10,20,30,40,50,60};
		int start=0;
		int end=arr.length-1;
		
		boolean found=false;
		while(start<=end) {
			int mid=(start+end)/2;
			if(arr[mid]==k) {
				found=true;
				break;
			}else if(arr[mid]>k) {
				end=mid-1;
			}else {
				start=mid+1;
			}
		}
		if(found==true) {
			System.out.println("Element found");
		}else {
			System.out.println("Element Not found");
		}
	}
}
