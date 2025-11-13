package e_binarysearch.b_multidimentional;

public class e_MatrixMedian {
    public static void main(String[] args) {
        // Given a row wise sorted matrix of size R*C where R and C are always odd, 
        // find the median of the matrix.
        int[][] arr = {{1,5,7,9,11},{2,3,4,5,10},{9,10,12,14,16}};
        System.out.println(median(arr));
    }
    static int median(int mat[][]) {
        int n = mat.length;
        int m = mat[0].length;
        int start = Integer.MAX_VALUE;
        int end = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++) {
            start = Math.min(start, mat[i][0]);
            end = Math.max(end, mat[i][m-1]);
        } 
        while(start <= end) {
            int mid = (start + end) / 2;
            int sum = 0;
            for(int i = 0; i < n; i++) {
                sum += fun(mat[i], mid);
            }
            System.out.println(mid + " " + sum);
            int half = (n * m) / 2;
           if(sum <= half) start = mid + 1;
           else end = mid - 1;
        }
        return start;
     }
    static int fun(int[] arr, int ele) {
        int start = 0;
        int end = arr.length - 1;
        while(start <= end) {
            int mid = (start + end) / 2;
            if(arr[mid] <= ele) start = mid + 1;
            else end = mid - 1;
        }
        return start;
    }
}
