class Solution {
    public int[] closestPrimes(int left, int right) {
        int arr[]={-1,-1};
        int prev = -1;
        int minDiff = Integer.MAX_VALUE;
        int i;
        for(i=left;i<=right;i++){
            if(prime(i)){
                if(prev!=-1&&(i-prev)<minDiff){
                    minDiff=i-prev;
                    arr[0]=prev;
                    arr[1]=i;
                }
                prev=i;
                /*if(minDiff<=2)
                break;*/
            }
        }
        return arr;
    }
    boolean prime(int n){
        int i,c=0;
        if(n<2)
        return false;
        for(i=2;i*i<=n;i++){
            if(n%i==0)
            return false;
        }
        return true;
    }
}