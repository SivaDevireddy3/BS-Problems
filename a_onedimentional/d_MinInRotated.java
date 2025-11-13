package e_binarysearch.a_onedimentional;

public class d_MinInRotated {
    public static void main(String[] args) {
        int[] arr = {1,2};
        System.out.println(fun1(arr));
        System.out.println(fun2(arr));
    }
    // Approach - 1
    static int fun1(int[] arr){
        int start = 0;
        int end = arr.length - 1;
        int ans = Integer.MAX_VALUE;
        while(start <= end){
            int mid = (start + end) / 2;
            if(arr[start] <= arr[mid]){
                ans = Math.min(ans,arr[start]);
                start = mid + 1;
            } else {
                ans = Math.min(ans,arr[mid]);
                end = mid - 1;
            }
        }
        return ans;
    }
    // Approach - 2
    static int fun2(int[] arr){
        int start = 0;
        int end = arr.length - 1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(mid != arr.length - 1 && arr[mid] > arr[mid + 1]) return arr[mid + 1];
            if(mid != 0 && arr[mid] < arr[mid - 1]) return arr[mid];
            else if(arr[start] <= arr[mid]) start = mid + 1;
            else end = mid -1;
        }
        return arr[0];
    }
}
