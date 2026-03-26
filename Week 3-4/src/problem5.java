import java.util.*;

public class Problem5{
    static int linear(String[] a,String t){
        for(int i=0;i<a.length;i++){
            if(a[i].equals(t)) return i;
        }
        return -1;
    }
    static int binary(String[] a,String t){
        int l=0,r=a.length-1;
        while(l<=r){
            int m=(l+r)/2;
            if(a[m].equals(t)) return m;
            if(a[m].compareTo(t)<0) l=m+1;
            else r=m-1;
        }
        return -1;
    }
    public static void main(String[] args){
        String[] a={"accA","accB","accB","accC"};
        Arrays.sort(a);
        linear(a,"accB");
        binary(a,"accB");
    }
}