package e_binarysearch.a_onedimentional;

public class c_RotatedSorted2 {
    public static void main(String[] args) {
        int[] arr = {3,3,1,3,3,3,3,3};
        System.out.println(fun(arr,1));
    }
    static int fun(int[] arr,int target){
        int start = 0;
        int end =  arr.length - 1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(arr[mid] == target) return mid;
            if(arr[start] == arr[mid] && arr[mid] == arr[end]){
                start++;
                end--;
                continue;
            }
            else if(arr[start] <= arr[mid]){
                if(arr[start] <= target && target <= arr[mid]) end = mid - 1;
                else start = mid + 1;
            }
            else{
                if(arr[mid] <= target && target <= arr[end]) start = mid + 1;
                else end = mid - 1;
            }
        }
        return -1;
    }
}
