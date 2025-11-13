package e_binarysearch.b_multidimentional;

public class d_PeakElement2 {
    public static void main(String[] args) {
        // A peak element in a 2D grid is an element that is strictly greater than all of its adjacent neighbors to the left, right, top, and bottom.
        // Given a 0-indexed m x n matrix mat where no two adjacent cells are equal, find any peak element mat[i][j] and return the length 2 array [i,j].
        // You may assume that the entire matrix is surrounded by an outer perimeter with the value -1 in each cell.
        // You must write an algorithm that runs in O(m log(n)) or O(n log(m)) time.
        int[][] arr = {{1,5,9,2},{2,3,5,4},{6,4,1,3}};
        int[] ans = findPeakGrid(arr);
        System.out.println(ans[0] + " " + ans[1]);
    }
    static int[] findPeakGrid(int[][] mat) {
        int start = 0;
        int end = mat[0].length - 1;
        while(start <= end){
            int mid = (start + end) / 2;
            int max = fun(mat,mid);
            int left = mid != 0 ? mat[max][mid - 1] : -1;
            int right = mid != mat[0].length - 1 ? mat[max][mid + 1] : -1;
            if(mat[max][mid] > left && mat[max][mid] > right) return new int[]{max,mid};
            else if(mat[max][mid] < left) end = mid - 1;
            else start = mid + 1;
        }
        return new int[]{-1,-1};
    }
    static int fun(int[][] arr,int col){
        int max = 0;
        int row = -1;
        for(int i = 0; i < arr.length; i++){
            if(arr[i][col] > max){
                max = arr[i][col];
                row = i;
            }
        }
        return row;
    }
}
