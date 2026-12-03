class Solution {
    public boolean isPalindrome(int x) {
        String s=String.valueOf(x);
        int left=0;
        int right=s.length()-1;
        boolean ispalindrome=true;

        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                ispalindrome=false;
                break;
            }
            left++;
            right--;
        }
        return ispalindrome;
    }
}