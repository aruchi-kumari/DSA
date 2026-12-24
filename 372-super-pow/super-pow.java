class Solution {
    public int superPow(int a, int[] b) {
        int ans=1;
        a=a%1337;
        for(int digit:b){
          ans=(power(ans,10)*power(a,digit))%1337;
        }
        return ans;
    }
    public int power(int a,int b){
        int result=1;
        for(int i=0;i<b;i++){
            result=(result*a)%1337;
        }
        return result;
    }
}