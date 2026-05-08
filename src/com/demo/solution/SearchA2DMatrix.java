package com.demo.solution;

public class SearchA2DMatrix {
	
   public static boolean searchMatrix(int[][] matrix, int target) {
	   
	   int start=0;
	   int row = matrix.length;
	   int col = matrix[0].length;
	   int end = row*col-1;
	   
	   while(start<=end) {
		   int mid = start+(end-start)/2;
		   int r = mid/col;
		   int c = mid%col;
		   
		   if(matrix[r][c]==target) {
			   return true;
		   }else if(matrix[r][c]>target) {
			   end = mid-1;
		   }else {
			   start=mid+1;
		   }
	   }
	
	   
	   return false;
        
    }

}
