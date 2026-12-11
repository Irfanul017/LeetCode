class Solution {
    public int splitArray(int[] nums, int k) {
        if( nums.length < k ) return -1;
        int low = Integer.MIN_VALUE , high  = 0;
        for(int i : nums){
            low = Math.max(low , i);
            high += i;
        }
        while( low <= high){
            int mid = low + (high - low)/2;
            int cntSubarray = no_of_subarray(nums , mid);
            if(cntSubarray > k) low = mid + 1;
            else high = mid - 1;
        }
        return low;
        
    }
    public static int no_of_subarray(int []arr , int k){
        int cntsub = 1 , sum = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(sum + arr[i] <= k){
                sum += arr[i];
            }
            else{
                cntsub++;
                sum = arr[i];
            }
        }
        return cntsub;
    }
}