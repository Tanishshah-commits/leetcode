class Solution {
    public void mark(int[] arr,int x){
        int i = 2;
        while((x * i)<arr.length){
            arr[x * i] = 0;
            i++;
        }
    }
    public int countPrimes(int n) {
        int[] a = new int[n];
        Arrays.fill(a,1);
        int ans = 0;
        for(int i =2;i<n;i++){
            if(a[i] == 1){
                mark(a,i);
            }
        }
        for(int i = 2;i<n ;i++){
            if(a[i] == 1){
                ans++;
            }
        }
        return ans;
    }
}