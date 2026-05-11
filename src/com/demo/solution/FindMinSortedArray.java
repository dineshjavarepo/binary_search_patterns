package com.demo.solution;

public class FindMinSortedArray {
	
	 public int findMin(int[] nums) {
		  
		 int left = 0, right = nums.length - 1;

	        while (left < right) {
	            int mid = left + (right - left) / 2;

	            // Minimum in right half
	            if (nums[mid] > nums[right]) {
	                left = mid + 1;
	            } 
	            // Minimum in left half (including mid)
	            else {
	                right = mid;
	            }
	        }

	        return nums[left];
		 
	        
	 }

}
