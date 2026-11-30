class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int ans = 1, curr =1, prev =0;
        for(int i=1; i<arr.length; i++){
            int sign = Integer.compare(arr[i],arr[i-1]);
            if(sign == 0){
                curr = 1;
            } else if(sign  == -prev){
                curr++;
            } else{
                curr = 2;
            }
            prev = sign;
            ans = Math.max(ans,curr);
        }
        return ans;
    }
}