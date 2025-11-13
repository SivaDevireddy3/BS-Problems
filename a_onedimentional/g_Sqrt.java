package e_binarysearch.a_onedimentional;

public class g_Sqrt {
    public static void main(String[] args) {
        for(int i = 37; i < 73; i++){
            System.out.println(fun(i));
        }
    }
    static long fun(int x){
        long low = 1;
		long high = x;
		while(low <= high){
		    long mid = (low + high) / 2;
		    if(mid * mid == x) return mid;
		    else if(mid * mid > x) high = mid - 1;
		    else low = mid + 1;
		}
		return high;
    }
}
