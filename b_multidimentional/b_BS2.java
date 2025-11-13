package e_binarysearch.b_multidimentional;

public class b_BS2 {
    public static void main(String[] args) {
        int[][] arr = {{1,4,6,8},{2,5,7,9},{3,6,8,10}};
        System.out.println(searchMatrix(arr, 5));
    }
    static boolean searchMatrix(int[][] m, int target) {
        int start = 0;
        int end = m[0].length - 1;
        while(start <= m.length - 1 && end >= 0){
            if(m[start][end] == target) return true;
            else if(m[start][end] > target) end--;
            else start++;
        }
        return false;
    }
}
