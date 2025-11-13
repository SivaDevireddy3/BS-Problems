package e_binarysearch.a_onedimentional;

public class h_NthRoot {
    public static void main(String[] args) {
        System.out.println(nthRoot(3, 343));
    }
    static int nthRoot(int n, int m)
    {
        if(n == 1) return m;
        int low = 1;
        int high = m;
        while(low <= high){
            int mid = (low + high) / 2;
            int ans = power(mid,n,m);
            if(ans == 0) return mid;
            else if(ans == 1) high = mid - 1;
            else low = mid + 1;
        }
        return -1;
    }
    static int power(int num,int pow,int val){
        long ans = 1;
        for(int i = 1; i <= pow; i++){
            ans *= num;
            if(ans > val) return 1;
        }
        if(ans == val) return 0;
        return -1;
    }
}
