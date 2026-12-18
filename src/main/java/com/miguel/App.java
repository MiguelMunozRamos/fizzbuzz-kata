package com.miguel;


public class App 
{
    public static void main( String[] args )
    {   
        System.out.println("***STAGE 1***");
        for (int i = 1; i <= 100; i++) {
            System.out.println(FizzBuzz.fizzBuzzStage1(i));
        }
                
        System.out.println("***STAGE 2***");
        for (int i = 1; i <= 100; i++) {
            System.out.println(FizzBuzz.fizzBuzzStage2(i));
        }
    }
}
