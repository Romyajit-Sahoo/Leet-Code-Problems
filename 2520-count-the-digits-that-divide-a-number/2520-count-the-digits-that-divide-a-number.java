class Solution {
    public int countDigits(int num) {
        int temp = num , count =0 ;
        while(temp != 0){
            int divd = temp % 10 ;

            if(num % divd == 0 ){
                count ++;
            }


            temp = temp / 10 ;


        }
        return count ;
    }
}