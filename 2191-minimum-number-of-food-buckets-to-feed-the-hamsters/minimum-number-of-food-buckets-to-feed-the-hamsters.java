class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // 1. Check if already fed by a bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                
                // 2. Try placing a bucket on the right (greedy choice)
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } 
                // 3. Otherwise, try placing a bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                } 
                // 4. Cannot feed this hamster
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}