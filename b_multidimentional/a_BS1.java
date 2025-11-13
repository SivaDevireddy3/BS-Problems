package e_binarysearch.b_multidimentional;
import java.util.Arrays;

public class a_BS1 {
    public static void main(String[] args) {
        // Sorted 2D Matrix
        int[][] arr = {{1,3,5,7}, {9,11,13,15}, {17,19,21,23}};
        System.out.println(Arrays.toString(searchMatrix(arr, 15)));
    }
    static int[] searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int start = 0;
        int end = n * m - 1;
        while(start <= end){
            int mid = (start + end) / 2;
            int row = mid / m;
            int col = mid % m;
            if(matrix[row][col] == target) return new int[]{row,col};
            else if(matrix[row][col] < target) start = mid + 1;
            else end = mid - 1;
        }
        return new int[]{-1,-1};
    }
}
