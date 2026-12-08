class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0")||num2.equals("0")){
            return "0";
        }
        int m=num1.length();
        int n=num2.length();

        int[] arr=new int[m+n];
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                int a=num1.charAt(i)-'0';
                int b=num2.charAt(j)-'0';
                int mul=a*b;
                int sum=mul+arr[i+j+1];
                arr[i+j+1]=sum%10;
                arr[i+j] +=sum/10;
                

            }
        }
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<arr.length;i++){
                if(sb.length()==0&& arr[i]==0){
                    continue;
                }
                sb.append(arr[i]);
            }
            
        return sb.toString();
    }
}