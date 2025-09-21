package com.vik;

public class MissingNumber {

    static int missingNumber(int[] inputArr, int n){
        int[] resArr = new int[n+1];
        for(int i = 0; i< inputArr.length; i++){
            resArr[inputArr[i]]++;
        }

        for(int i = 1; i<=n; i++){
            if(resArr[i] == 0){
                //System.out.println("missing number = "+ i);
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
      int[] input = {1,4,2,5};
      System.out.println("Missing Number => "+ missingNumber(input, 5));
    }
}
