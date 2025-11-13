package e_binarysearch.a_onedimentional;

public class k_KthMissingPositive {
    public static void main(String[] args) {
        // Given a sorted array arr of positive integers, and an integer k.
        // Return the kth positive integer that is missing from this array.
        int[] arr = {3,7,11,17,25};
        System.out.println(findKth(arr, 7));
    }
    // Better Solution -> find no.of missing numbers
    static int findKth(int[] arr, int k) {
        int start = 0;
        int end = arr.length - 1;
        while(start <= end){
            int mid = (start + end) / 2;
            if((arr[mid] - (mid + 1)) < k) start = mid + 1;
            else end = mid - 1;
        }
        return arr[end] - ((arr[end] - (end + 1)) - k);
        // arr[end] - (arr[end] - end - 1 - k);
        // arr[end] - arr[end] + end + 1 + k;
        // end + 1 + k -> start = end + 1
        //return start + k;
    }
    // Brute Force
    static int findKthPositive(int[] arr, int k) {
        for(int i = 0; i < arr.length; i++){
            if(arr[i] <= k) k++;
            else break;
        }
        return k;
    }
}
