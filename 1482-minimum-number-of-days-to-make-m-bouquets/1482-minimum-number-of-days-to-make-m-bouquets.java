class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if((long)m * k > bloomDay.length) return -1;

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        int ans = -1 ;

        for (int day : bloomDay) {
            low = Math.min(low, day);
            high = Math.max(high, day);
        }
        while( low <= high){
            int mid = low +(high - low) /2;
            if(possible(bloomDay , mid , m , k) == true){
                ans = mid ;
                high = mid - 1 ;
            }
            else{
                low = mid + 1 ;
            }
        }
        return ans ;
        
    }

    public boolean possible(int []arr , int day , int m , int k){
        int n = arr.length;
        int no_of_bouquets = 0; int count = 0;

        for(int i = 0 ; i < n ; i++){

            if(arr[i] <= day){
                count++;
            }
            else{
                no_of_bouquets += (count / k);
                count = 0; 
            }
        }
        no_of_bouquets += (count / k);
        return no_of_bouquets >= m ;
        


    }
}