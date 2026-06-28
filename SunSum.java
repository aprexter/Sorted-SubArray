package SubArray;

import java.util.Arrays;

public class SunSum {
    public static  void SecMethod(){
        int a[]={5,-3,2,-7,6,5,8,-4,11,-10,15};
        int pre=0;
        pre=a[0];
        int sum;
        long largest=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            pre=pre+a[i];
            for(int j=i;j<a.length;j++){
                if(i!=0){
                    sum=pre-a[j];
                }
                else
                    sum=pre;
                if(sum>largest){
                    System.out.println(i+" "+ j);
                    largest=sum;
                }
            }
        }
        System.out.println(largest);
    }

    public static void main(String[] args) {
        int a[]={5,-3,2,-7,6,5,8,-4,11,-10,-15};
        int pre[]= new int[a.length];
        pre[0]=a[0];
        for(int i=1;i<a.length;i++){
            pre[i]=pre[i-1]+a[i];
        }
        System.out.println(Arrays.toString(pre));
        int sum;
        long largest=Integer.MIN_VALUE;
        for(int i=0;i<pre.length;i++){
            sum=0;
            for(int j=i;j<pre.length;j++){
                if(i!=0){
                    sum=pre[j]-pre[i-1];

                }
                else
                    sum=pre[j];
                if(sum>largest){
                    System.out.println(i+" "+ j);
                    largest=sum;
                }
            }
        }
        System.out.println(largest);
        SecMethod();
    }
}
