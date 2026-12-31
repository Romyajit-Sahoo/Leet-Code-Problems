class Solution {
    public int countDigits(int num) {
        int count = 0 ;
        String s = Integer.toString(num);
        int[] digits = new int[s.length()];

        for (int i = 0; i < s.length(); i++) {
            digits[i] = s.charAt(i) - '0';
        }
        for(int i = 0 ; i < digits.length ; i ++){
            if(num % digits[i] == 0){
                count++;
            }
        }
        return count;
    }
}