package com.demo.solution;

public class SearchInRotatedSortedArrayII {
	
    public boolean search(int[] nums, int target) {
    	
    	int start=0, end=nums.length-1;
    	
    	while(start<=end) {
    		int mid = (start+end)/2;
    		
    		if(nums[mid]==target) return true;
    		
    		if(nums[start]==nums[end]) {
    			start++;
    			continue;
    		}
    		
    		if(nums[start]<=nums[mid]) { //left side sorted
    			if(nums[start]<=target && target < nums[mid]) {
    				end=mid-1;
    			}else {
    				start=mid+1;
    			}
    			
    		}else { //right side sorted
    			if(nums[end]>= target && target > nums[mid]) {
    				start = mid+1;
    			}else {
    				end=mid-1;
    			}
    		}
    	}
        
    	return false;
    }

}
