import java.util.*;

class Client{
    String id;
    int risk;
    int balance;
    Client(String i,int r,int b){id=i;risk=r;balance=b;}
}

public class Problem2{
    static void bubble(Client[] a){
        int n=a.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(a[j].risk>a[j+1].risk){
                    Client t=a[j];a[j]=a[j+1];a[j+1]=t;
                }
            }
        }
    }
    static void insertion(Client[] a){
        for(int i=1;i<a.length;i++){
            Client key=a[i];
            int j=i-1;
            while(j>=0 && a[j].risk<key.risk){
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=key;
        }
    }
    public static void main(String[] args){
        Client[] a={
                new Client("C",80,1000),
                new Client("A",20,2000),
                new Client("B",50,1500)
        };
        bubble(a);
        insertion(a);
    }
}