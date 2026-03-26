import java.util.*;

class Asset{
    String name;
    double ret;
    double vol;
    Asset(String n,double r,double v){name=n;ret=r;vol=v;}
}

public class Problem4{
    static void mergeSort(Asset[] a,int l,int r){
        if(l<r){
            int m=(l+r)/2;
            mergeSort(a,l,m);
            mergeSort(a,m+1,r);
            merge(a,l,m,r);
        }
    }
    static void merge(Asset[] a,int l,int m,int r){
        Asset[] t=new Asset[r-l+1];
        int i=l,j=m+1,k=0;
        while(i<=m && j<=r){
            if(a[i].ret<=a[j].ret) t[k++]=a[i++];
            else t[k++]=a[j++];
        }
        while(i<=m) t[k++]=a[i++];
        while(j<=r) t[k++]=a[j++];
        for(i=0;i<t.length;i++) a[l+i]=t[i];
    }
    static void quick(Asset[] a,int l,int r){
        if(l<r){
            int p=part(a,l,r);
            quick(a,l,p-1);
            quick(a,p+1,r);
        }
    }
    static int part(Asset[] a,int l,int r){
        double p=a[r].ret;
        int i=l-1;
        for(int j=l;j<r;j++){
            if(a[j].ret>p){
                i++;
                Asset t=a[i];a[i]=a[j];a[j]=t;
            }
        }
        Asset t=a[i+1];a[i+1]=a[r];a[r]=t;
        return i+1;
    }
    public static void main(String[] args){
        Asset[] a={
                new Asset("AAPL",12,3),
                new Asset("TSLA",8,5),
                new Asset("GOOG",15,2)
        };
        mergeSort(a,0,a.length-1);
        quick(a,0,a.length-1);
    }
}