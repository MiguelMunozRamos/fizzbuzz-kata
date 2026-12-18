package com.miguel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest 
{   
    //Pruebas Stage1

    //Números que no son múltiplos de 3 ni de 5
    @Test
    void testNoMultiplo() {
        assertEquals("1", FizzBuzz.fizzBuzzStage1(1));
        assertEquals("2", FizzBuzz.fizzBuzzStage1(2));
        assertEquals("7", FizzBuzz.fizzBuzzStage1(7));
        assertEquals("53", FizzBuzz.fizzBuzzStage1(53));
    }

    //Múltiplos únicamente de 3
    @Test
    void testFizz() {
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage1(3));
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage1(6));
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage1(9));
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage1(99));
    }

    //Múltiplos únicamente de 5
    @Test
    void testBuzz() {
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage1(5));
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage1(10));
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage1(25));
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage1(100));
    }

    //Múltiplos de 3 y de 5 simultáneamente
    @Test
    void testFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzzStage1(15));
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzzStage1(30));
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzzStage1(45));
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzzStage1(90));
    }

    //Comprobar que los dígitos no afectan al Stage 1
    @Test
    void testIgnorarDigitos() {
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage1(33));
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage1(35));
        assertEquals("53", FizzBuzz.fizzBuzzStage1(53));
    }

    //Pruebas Stage2

    //Números que no cumplen ninguna condición
    @Test
    void testNoMultiploNoDigito() {
        assertEquals("1", FizzBuzz.fizzBuzzStage2(1));
        assertEquals("2", FizzBuzz.fizzBuzzStage2(2));
        assertEquals("7", FizzBuzz.fizzBuzzStage2(7));
        assertEquals("22", FizzBuzz.fizzBuzzStage2(22));
        assertEquals("97", FizzBuzz.fizzBuzzStage2(97));
    }

    //Coincidencias únicamente por divisibilidad
    @Test
    void testMultiplo() {
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage2(6));
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage2(9));
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage2(99));
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage2(10));
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage2(20));
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzzStage2(90));
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage2(100));
    }

    //Coincidencias por contener los dígitos 3 y/o 5
    @Test
    void testDigitos() {
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage2(13));
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage2(23));
        assertEquals("Fizz", FizzBuzz.fizzBuzzStage2(31));
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage2(52));
        assertEquals("Buzz", FizzBuzz.fizzBuzzStage2(58));
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzzStage2(53));
    }

    //Coincidencias por divisibilidad y presencia del mismo dígito
    @Test
    void testMultiploDigito() {
        assertEquals("FizzFizz", FizzBuzz.fizzBuzzStage2(3));
        assertEquals("FizzFizz", FizzBuzz.fizzBuzzStage2(33));
        assertEquals("FizzFizz", FizzBuzz.fizzBuzzStage2(63));
        assertEquals("BuzzBuzz", FizzBuzz.fizzBuzzStage2(5));
        assertEquals("BuzzBuzz", FizzBuzz.fizzBuzzStage2(25));
        assertEquals("BuzzBuzz", FizzBuzz.fizzBuzzStage2(55));
    }

    //Combinaciones de varias condiciones
    @Test
    void testCombinacionCondiciones() {
        assertEquals("FizzBuzzBuzz", FizzBuzz.fizzBuzzStage2(15));
        assertEquals("FizzFizzBuzz", FizzBuzz.fizzBuzzStage2(30));
        assertEquals("FizzBuzzBuzz", FizzBuzz.fizzBuzzStage2(35));
        assertEquals("FizzBuzzBuzz", FizzBuzz.fizzBuzzStage2(45));
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzzStage2(51));
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzzStage2(54));
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzzStage2(57));
        assertEquals("FizzBuzzBuzz", FizzBuzz.fizzBuzzStage2(75));
    }

}
