class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int reverse = 0;
        int org = x;
        while(x>0){
            int temp = x%10;
            reverse = reverse*10 + temp;
            x = x/10;
        }
        if(org == reverse){
            return true;
        }
        return false;
    }
}