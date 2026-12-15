class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;

        if(row == 0 || col == 0 ) return false;
        int low = 0 , high = (row * col) - 1;
        while( low <= high){
            int mid = low + (high - low) / 2;
            if(matrix[mid/col][mid%col] == target) return true;
            if(matrix[mid/col][mid%col] < target) low = mid + 1;
            else high = mid - 1;
            
        }
           
        return false;
        
    }
}