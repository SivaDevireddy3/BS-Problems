package e_binarysearch.b_multidimentional;

public class c_RowWithMaxOnes {
    public static void main(String[] args) {
        int[][] arr = {{0,0,1,1,1},{0,1,1,1,1},{0,1,1,1,1}};
        System.out.println(rowWithMax1s(arr, 3, 5));
    }
    static int rowWithMax1s(int arr[][], int n, int m) {
        int row = -1;
        int max = 0;
        for(int i = 0; i < arr.length; i++){
            int index = fun(arr[i],m);
            if(m - index > max){
                max = m - index;
                row = i;
            }
        }
        return row;
    }
    static int fun(int[] arr,int m){
        int start = 0;
        int end = m - 1;
        int ans = m;
        while(start <= end){
          int mid = (start + end) / 2;
          if(arr[mid] == 1){
              ans = mid;
              end = mid - 1;
          } else {
              start = mid + 1;
          } 
        }
        return ans;
    }
}