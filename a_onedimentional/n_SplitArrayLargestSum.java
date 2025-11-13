package e_binarysearch.a_onedimentional;

public class n_SplitArrayLargestSum {
    public static void main(String[] args) {
        int[] arr = {7,2,5,10,8};
        System.out.println(splitArray(arr, 2));
    }
    static int splitArray(int[] nums, int k) {
        int start = 0;
        int end = 0;
        for(int i : nums){
            start = Math.max(i,start);
            end += i;
        }
        int ans = end;
        while(start <= end){
            int mid = (start + end) / 2;
            int count = fun(nums,mid);
            if(count <= k){
                ans = mid;
                end = mid - 1;
            }
            else start = mid + 1;
        }
        return ans;
    }
    static int fun(int[] arr,int n){
        int count = 0;
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            if(sum + arr[i] <= n) sum += arr[i];
            else {
                count++;
                sum = arr[i];
            }
        }
        if(sum != 0) count++;
        return count;
    }
}
