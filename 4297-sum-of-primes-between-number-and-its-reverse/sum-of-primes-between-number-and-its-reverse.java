class Solution {
    public int sumOfPrimesInRange(int n) {
        int i,rev=0,sum=0;
        int temp=n;
        while(temp!=0){
            rev=rev*10+temp%10;
            temp=temp/10;
        }
        int start=Math.min(n,rev);
        int end=Math.max(n,rev);
        for(i=start;i<=end;i++){
            if(prime(i))
            sum=sum+i;
        }
        return sum;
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