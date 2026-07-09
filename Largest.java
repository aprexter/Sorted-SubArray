package SubArray;

import java.util.HashMap;

public class Largest {
    public static void main(String[] args) {
        int ar[]={-4,1,3,5,-2,-1,2,1,-5};
        int n=ar.length;
        int cum=0;
        int len=0;
        HashMap<Integer,Integer> hm=new HashMap<>();
        hm.put(cum,-1);
        for(int i=0;i<n;i++){
            cum+=ar[i];
            if(!hm.containsKey(cum)){
                hm.put(ar[i],i);
            }else if(i-hm.get(cum)>len){
                len=i-hm.get(cum);
            }
        }
        System.out.println(len);

    }
}
