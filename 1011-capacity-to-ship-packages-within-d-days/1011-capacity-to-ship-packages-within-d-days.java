class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = Integer.MIN_VALUE ,  high = 0;
        for(int i : weights){
            low = Math.max(i,low);
            high += i; 
        }

        while( low <= high){
            int mid = low +(high - low)/2;
            int dayRequire = calculateDays(weights , mid);
            if(dayRequire <= days){
                high = mid - 1;
            }
            else low = mid + 1;
        }
        return low ;
        
    }
    public int calculateDays(int []arr , int capacity){
        int days = 1 , load = 0;

        for(int i = 0; i < arr.length ; i++){
            if(load + arr[i] > capacity){
                days = days + 1;
                load = arr[i];
            }
            else{
                load += arr[i];
            }
        }
        return days;
    }
}