package SubArray;

import java.util.HashMap;
import java.util.HashSet;

public class UniqueInSubArray {
    public static void main(String[] args) {
        HashMap<Integer, Integer> hash = new HashMap<>();
        int a[] = {2, 4, 4, 3, 8, 3, 9, 4, 9, 4, 10};
        int k = 4;
        int s = 0;
        int e = k - 1;
        for (int i = 0; i <= e; i++) {
            hash.put(a[i], hash.getOrDefault(a[i], 0) + 1);
        }
        System.out.println(hash.size());

        for (int i = e + 1; i < a.length; i++) {
            hash.put(a[i], hash.getOrDefault(a[i], 0) + 1);

            hash.put(a[i - k], hash.get(a[i - k]) - 1);

            if (hash.get(a[i - k]) == 0) {
                hash.remove(a[i - k]);
            }
            System.out.println(hash.size());

        }
    }
}
