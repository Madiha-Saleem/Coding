class Solution {
    public int findGCD(int[] nums) {
        Arrays.sort(nums);
        int a=nums[0];
        int b=nums[nums.length-1];
        int temp;
        while(a!=b){
            if(a>b)
            a=a-b;
            else
            b=b-a;
        }
        return a;
    }
}


/*
    int temp;
    while(b!=0){
        temp=b;
        b=a%b;
        a=temp;
    }
*/