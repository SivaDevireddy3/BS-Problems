package e_binarysearch.a_onedimentional;

import java.util.Arrays;

public class l_AggressiveCows {
    // https://leetcode.com/problems/magnetic-force-between-two-balls/description/
    public static void main(String[] args) {
        // You are given an array 'arr' consisting of 'n' integers which denote the position of a stall.
        // You are also given an integer 'k' which denotes the number of aggressive cows.
        // You are given the task of assigning stalls to 'k' cows such that the minimum distance between any two of them is the maximum possible.
        // Print the maximum possible minimum distance.

        int[] arr = {0,3,4,7,10,9};
        System.out.println(aggressiveCows(arr, 3));
    }
    static int aggressiveCows(int []stalls, int k) {
        Arrays.sort(stalls);
        int start = 1;
        int end = stalls[stalls.length - 1] - stalls[0];
        int ans = -1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(canWePlace(stalls,k,mid)){
                start = mid + 1;
                ans = mid;
            }
            else end = mid - 1;
        }
        // return end  -> opposite polarity, intially end is at not possible case
        return ans;
    }
    static boolean canWePlace(int[] arr,int cows,int dist){
        int count = 1;
        int lastCowPlaced = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] - lastCowPlaced >= dist) {
                count++;
                lastCowPlaced = arr[i];
            }
            if(count >= cows) return true;
        }
        return false;
    }
}
