package com.example.solid;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzTest{
    @Test
    void fizzbuzz_nIsNotModOfThreeAndFive_n() {
        //arrange 
        int number = 1;
        String expected = "1";
        //act
        String result = FizzBuzz.fizzbuzz(number);
        //assert
        assertEquals (expected,result);
    }
    @Test
    void fizzbuzz_nIsOnlyModOfThree_Fizz() {
        //arrange 
        int number = 3;
        String expected = "Fizz";
        //act
        String result = FizzBuzz.fizzbuzz(number);
        //assert
        assertEquals (expected, result);
    }

    @Test
    void fizzbuzz_nIsOnlyModOfFive_Buzz() {
         //arrange 
        int number = 5;
        String expected = "Buzz";
        //act
        String result = FizzBuzz.fizzbuzz(number);
        //assert
        assertEquals (expected, result);
    }

    @Test
    void fizzbuzz_nIsModOfThreeAndFive_FizzBuzz() {
        //arrange 
        int number = 15;
        String expected = "FizzBuzz";
        //act
        String result = FizzBuzz.fizzbuzz(number);
        //assert
        assertEquals (expected, result);
    }
    
        @Test
    void fizzbuzz_nIsNotPositive_ReturnsNotPositiveMessage() {
        //arrange 
        int number = -1;
        String expected = "Number is not positive";
        //act
        String result = FizzBuzz.fizzbuzz(number);
        //assert
        assertEquals (expected, result);
    }
}