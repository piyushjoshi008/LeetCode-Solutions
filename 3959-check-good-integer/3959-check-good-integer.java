class Solution {

    public boolean checkGoodInteger(int n) {
        long sum=0;
        long squaresum=0;
        while(n>0){
            int temp=n%10;
            sum+=temp;
            squaresum+=(temp*temp);
            n=n/10;
        }
        return squaresum-sum>=50?true:false;
    }
}