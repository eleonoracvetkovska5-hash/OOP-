package oopprinciples;

import oopprinciples.calculator.Calculator;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculatorTests {
    Calculator calculator1 = new Calculator(20, 10);
    Calculator calculator2 = new Calculator(); //num1, num2 nemaat vrednosti vo momentov.

    @Test
    public void calculatorTest(){

        assertEquals(20,calculator1.getNum1());
        assertEquals(10,calculator1.getNum2());

        assertEquals(30,calculator1.calculations("+"));
        assertEquals(10, calculator1.calculations("-"));
        assertEquals(200, calculator1.calculations("*"));
        assertEquals(2, calculator1.calculations("/"));

        calculator2.setNum1(100); //num1= 100 tuka im zadavame vrednost, gore nemaa
        calculator2.setNum2(50); //num2=50

        assertEquals(150, calculator2.calculations("+"));
        assertEquals(50, calculator2.calculations("-"));
        assertEquals(5000, calculator2.calculations("*"));
        assertEquals(2, calculator2.calculations("/"));

        assertEquals(10,calculator1.addition(5,5));
        assertEquals(15, calculator1.addition(5,5,5));
        assertEquals(20, calculator1.addition(5,5,5,5));

    }
}
