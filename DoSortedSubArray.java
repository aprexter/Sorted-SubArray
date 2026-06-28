package SubArray;

import java.util.Arrays;

public class DoSortedSubArray {
    public static boolean outOfOrder(int a[], int i){
        if(i==0){
            return a[i]>a[i+1];
        } else if(i==a.length-1){
            return a[i]<a[i-1];
        } else
            return a[i]<a[i-1] || a[i]>a[i+1];
    }
    public static void SecMeth(){
        int a[]= {1,2,3,4,7,9,10,5,6,8,8};
        long largest=Integer.MIN_VALUE;
        long small=Integer.MAX_VALUE;
        int p=0, q=0;
        int s=0;
        int e=a.length-1;
        for (int i=0;i<a.length;i++){
            if(outOfOrder(a,i)){
                if(a[i]>largest){
                    largest=a[i];
                    q=i;
                } else {
                    small=a[i];
                    p=i;
                }
            }
        }
        while(a[s]<=small){
            s++;
        }
        while(a[e]>=largest){
            e--;
        }
        System.out.println(small +" " + p+" "+ largest+ " "+ q);
        System.out.println(s+" "+ e);

    }
    public static void main(String[] args) {
        int a[]= {1,2,3,4,7,9,10,5,6,8,8};
        int res[]=a.clone();
        System.out.println(Arrays.toString(res));
        Arrays.sort(res);
        System.out.println(Arrays.toString(res));

        int s=0;
        int e=a.length-1;
        while(a[s]==res[s]){
            s++;
        }
        while(a[e]==res[e]){
            e--;
        }
        System.out.println(s + " "+ e);

        SecMeth();
    }
}
