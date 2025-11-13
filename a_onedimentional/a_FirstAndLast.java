package e_binarysearch.a_onedimentional;
import java.util.Arrays;
public class a_FirstAndLast {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,3,3};
        System.out.println(Arrays.toString(fun(arr,3)));
    }
    static int[] fun(int[] arr,int tar){
        return new int[]{BS(arr,true,tar),BS(arr,false,tar)};
    }
    static int BS(int[] arr,boolean b,int target){
        int start = 0;
        int end = arr.length - 1;
        int ans = -1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(arr[mid] == target){
                ans = mid;
                if(b) end = mid - 1;
                else start = mid + 1;
            } else if(arr[mid] > target) end = mid - 1;
            else start = mid + 1;
        }
        return ans;
    }
}
