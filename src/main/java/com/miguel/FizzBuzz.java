package com.miguel;

public class FizzBuzz {

    public static String fizzBuzzStage1(int num){
        String result = "";

        //Si cumple ambas FizzBuzz
        if(num % 3 == 0 && num % 5 == 0){
            result = "FizzBuzz";
        }

        //Condiciones para Fizz
        else if(num % 3 == 0){
            result = "Fizz";
        }
          
        //Condiciones para Buzz
        else if(num % 5 == 0){
            result = "Buzz";
        }
        
        //Si no cumple ninguna condición devolvemos el valor del número
        else{
            result = String.valueOf(num);
        }

        return result;
    }


    public static String fizzBuzzStage2(int num){
        String result = "";
        String digitos = String.valueOf(num);
        boolean hay3 = false;
        boolean hay5 = false;

        for (int i = 0; i<digitos.length(); i++){
            char dig = digitos.charAt(i);

            if(dig == '3'){
                hay3 = true;
            }

            if (dig == '5'){
                hay5 = true;
            }           
        }

        //Condiciones para Fizz
        if (num % 3 == 0) {
            result += "Fizz";
        }

        if (hay3) {
            result += "Fizz";
        }

        //Condiciones para Buzz
        if (num % 5 == 0) {
            result += "Buzz";
        }

        if (hay5) {
            result += "Buzz";
        }

        //Si no cumple ninguna condición devolvemos el valor del número
        if(result.isEmpty()){
            result = digitos;
        }

            return result;
        }
}
