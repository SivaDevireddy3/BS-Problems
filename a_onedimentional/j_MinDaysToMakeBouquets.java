package e_binarysearch.a_onedimentional;

public class j_MinDaysToMakeBouquets {
    public static void main(String[] args) {
        //You are given an integer array bloomDay, an integer m and an integer k.
        // You want to make m bouquets. To make a bouquet, you need to use k adjacent flowers from the garden.
        // The garden consists of n flowers, the ith flower will bloom in the bloomDay[i] and then can be used in exactly one bouquet.
        // Return the minimum number of days you need to wait to be able to make m bouquets from the garden. If it is impossible to make m bouquets return -1.

        int[] arr = {7,7,7,7,12,11,7,7};
        System.out.println(minDays(arr,2,3));
    }
    static int minDays(int[] b, int m, int k) {
        if((long)m * (long)k > b.length) return -1;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i : b) {
            max = Math.max(max,i);
            min = Math.min(min,i);
        }
        long start = min;
        long end = max;
        long ans = max;
        while(start <= end){
            long mid = (start + end) / 2;
            int flow = fun(b,mid,k);
            if(flow >= m){
                ans = Math.min(ans,mid);
                end = mid - 1;
            }
            else start = mid + 1;
        }
        return (int)ans;
    }
    static int fun(int[] arr,long d,int k){
        int count = 0;
        int ans = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] <= d) count++;
            else {
                ans += count / k;
                count = 0;
            }
        }
        ans += count / k;
        return ans;
    }
}
