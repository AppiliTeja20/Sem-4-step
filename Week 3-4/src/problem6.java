import java.util.*;

public class Problem6{
    static int floor(int[] a,int x){
        int l=0,r=a.length-1,ans=-1;
        while(l<=r){
            int m=(l+r)/2;
            if(a[m]<=x){
                ans=a[m];
                l=m+1;
            }else r=m-1;
        }
        return ans;
    }
    static int ceil(int[] a,int x){
        int l=0,r=a.length-1,ans=-1;
        while(l<=r){
            int m=(l+r)/2;
            if(a[m]>=x){
                ans=a[m];
                r=m-1;
            }else l=m+1;
        }
        return ans;
    }
    public static void main(String[] args){
        int[] a={10,25,50,100};
        floor(a,30);
        ceil(a,30);
    }
}