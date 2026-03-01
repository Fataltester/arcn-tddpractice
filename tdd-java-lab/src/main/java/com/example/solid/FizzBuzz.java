package com.example.solid;

public class FizzBuzz{
    public static String fizzbuzz(int n){
        if (positiveValidation(n)){
            if (MultipleOfThree(n) && MultipleOfFive(n)){
                return "FizzBuzz";
            }
            else if(MultipleOfThree(n) && !MultipleOfFive(n)){
                return "Fizz";
            }
            else if(!MultipleOfThree(n) && MultipleOfFive(n)){
                return "Buzz";
            }else{
                return String.valueOf(n);
            }
        }
        return "Number is not positive";
    }
    

    private static boolean MultipleOfThree(int n){
        if(n%3 == 0){
            return true;
        }else{
            return false;
        }
    }

    private static boolean MultipleOfFive(int n){
        if(n%5 == 0){
            return true;
        }else{
            return false;
        }
    }

    private static boolean positiveValidation(int n){
        if(n > 0){
            return true;
        }else{
            return false;
        }
    }
    
}