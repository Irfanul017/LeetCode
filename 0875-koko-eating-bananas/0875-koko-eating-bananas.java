class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int low = 1 , high = maxElementPile(piles);
        int ans = high;

        while(low <= high){
            int mid = low + (high - low) / 2;
            long requireTime = calculateHours(piles , mid);
            if(requireTime <= h) {
                ans = mid;
                high = mid - 1;

            }else low = mid + 1;

        }
        return ans; 
     
    }
    public long calculateHours(int []arr , int hours){
        long totalHours = 0;
        for(int i = 0 ; i < arr.length; i++){
            totalHours += (arr[i] + hours -1)/ hours;
        }
        return totalHours;
    }
    public int maxElementPile(int []arr){
        int max = arr[0];
        for(int i = 1 ; i < arr.length ; i++){
            if(arr[i] > max) max = arr[i];
        }
        return max ;
    }
}