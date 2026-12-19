class Solution {
    public boolean threeFibonacciSum(int n) {
        int a=0,b=1,c=1,sum=2;
        while(sum<n){
            a=b;
            b=c;
            c=a+b;
            sum=a+b+c;
        }
        return sum==n;
    }
}