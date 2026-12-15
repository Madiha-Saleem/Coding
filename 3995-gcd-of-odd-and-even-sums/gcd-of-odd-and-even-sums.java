class Solution {
    public int gcdOfOddEvenSums(int n) {
        int sume=n*(n+1);
        int sumo=n*n;
        /*int i=2,j=1,k=0,sume=0,sumo=0;
        while(k<=n){
            sume=sume+j;
            j=j+2;
            sumo=sumo+i;
            i=i+2;
            k++;
        }*/
        while(sume!=sumo){
            if(sume>sumo)
            sume=sume-sumo;
            else
            sumo=sumo-sume;
        }
        return sume;
    }
}


/*
class Solution {
    public int gcdOfOddEvenSums(int n) {
        return n;
    }
}*/