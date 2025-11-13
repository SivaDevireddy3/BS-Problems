package e_binarysearch.a_onedimentional;

public class i_KokoEatingBananas {
    public static void main(String[] args) {
        // Koko loves to eat bananas. There are n piles of bananas, the ith pile has piles[i] bananas. 
        // Koko can decide her bananas-per-hour eating speed of k. 
        // Each hour, she chooses some pile of bananas and eats k bananas from that pile. 
        //  -> Return the minimum integer k such that she can eat all the bananas within h hours.

        int[] arr = {3,6,7,11};
        System.out.println(minEatingSpeed(arr,8));
    }
    static int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for(int i : piles) {
            if(i >  max){
                max = i;
            }
        }
        if(piles.length == h) return max;
        long start = 1;
        long end = max;
        long ans = max;
        while(start <= end){
            long mid = (start + end) / 2;
            long time = fun(piles,mid);
            if(time <= h){
                ans = Math.min(ans,mid);
                end = mid - 1;
            }
            else start = mid + 1;
        }
        return (int)ans;
    }
    static long fun(int[] arr,long n){
        long time = 0;
        for(int i : arr){
            long k = i / n;
            long rem = i % n;
            if(rem == 0) time += k;
            else time += k + 1;
        }
        return time;
    }
}
