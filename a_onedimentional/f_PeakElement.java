package e_binarysearch.a_onedimentional;

public class f_PeakElement {
    public static void main(String[] args) {
        // A peak element is an element that is strictly greater than its neighbors.
        // Given a 0-indexed integer array nums,find a peak element, and return its index. 
        // If the array contains multiple peaks,return the index to any of the peaks.
        int[] arr = {1,2,3,4,5};
        System.err.println(findPeakElement(arr));
    }
    static int findPeakElement(int[] arr) {
        int n = arr.length;
        if(n == 1) return 0;
        if(arr[0] > arr[1]) return 0;
        if(arr[n - 1] > arr[n - 2]) return n - 1;
        int start = 1;
        int end = n - 2;
        while(start <= end){
            int mid = (start + end) / 2;
            if(arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]){
                return arr[mid];
            } 
            else if(arr[mid - 1] < arr[mid]){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return -1;
    }
}
