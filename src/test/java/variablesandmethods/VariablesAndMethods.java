package variablesandmethods;
import java.lang.System;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class VariablesAndMethods  {

    int x = 10;
    //integral types
    short shortVar = 120;
    int intVar = 10000;
    long longVar = 20000;

    //floating point types
    float floatVar = 3.14f;
    double doubleVar = 3.14;

    //characters
    char charVar0 = '!';
    char charVar1 = 'a';
    char charVar2 = '1';
    char charVar3 = '1';
    int p;
    Integer l = null;

    char returnTheChar(char c){
        return c;
    }

    //Booleans
    boolean booleanVarTrue = true;
    boolean booleanVarFalse = false;

    //parametri (metodi)
    int additionOfTwoNumbersWithoutParameters() {
        int x = 10;
        int y = 20;

        return x + y;
    }

    int additionOfTwoNumbersWithParameters(int x, int y) {
        return x+y;
    }

    void printSomeTextWithoutParams(){
        System.out.println("I am a void method without parameters");
    }


    void printSomeTextWithParams(String text){
        System.out.println(text);
    }

    //domasna napisi odzemanje, mnozenje, delenje, i bonus probaj kombinacii!

    int substractionOfTwoNumbersWithoutParameters(){
        int x = 20;
        int y = 12;

        return x - y;

    }

   int substractionOfTwoNumbersWithParameters(int x, int y){
        return x - y;
   }

   int multiplicatiOfTwoNumbersWithoutParams(){
       int x = 20;
       int y = 12;

       return x*y;
   }

int divisionOfTwoNumbersWithoutParams(){
    int x = 20;
    int y = 12;

    return x/y;
}
int divisonOfTwoNumbersWithParams(int x, int y){
        return x/y;
}

int multiplicationOfTwoNumbersWithParams(int x, int y){
        return x*y;
}

@Test
public void test9(){
    System.out.println(substractionOfTwoNumbersWithoutParameters());
    System.out.println(substractionOfTwoNumbersWithParameters(20,12));
    System.out.println( multiplicatiOfTwoNumbersWithoutParams());
    System.out.println(multiplicationOfTwoNumbersWithParams(20,12));
    System.out.println(divisionOfTwoNumbersWithoutParams());
    System.out.println(divisonOfTwoNumbersWithParams(20,12));
    System.out.println(divisonOfTwoNumbersWithParams(20,12) -multiplicationOfTwoNumbersWithParams(20,12) );
    System.out.println(substractionOfTwoNumbersWithoutParameters() *multiplicationOfTwoNumbersWithParams(20,12));
    System.out.println(divisionOfTwoNumbersWithoutParams()/substractionOfTwoNumbersWithoutParameters());
}
//asert dali 95 so 96 e isto ili ne,  samo equals//


//asserts

@Test
public void test10() {
    System.out.println(substractionOfTwoNumbersWithoutParameters());
    assertEquals(8, substractionOfTwoNumbersWithoutParameters());
}

//briseme sout zosto validirame
@Test
public void test11(){
        assertEquals(240, multiplicationOfTwoNumbersWithParams(20,12));
    }
@Test
public void test12(){
        assertEquals(2, divisonOfTwoNumbersWithParams(20,12));
}

@Test
public void returnCharTest(){
        assertEquals('X', returnTheChar(  'X'));
    }


@Test
public void test5(){
        printSomeTextWithoutParams();
        printSomeTextWithParams("i am a void method with parameters");
        printSomeTextWithParams("112326653");
        printSomeTextWithParams("!!!free 34556 DEFRG");
    }


    @Test
    public void test3() {
        System.out.println(additionOfTwoNumbersWithParameters(10,20));
        System.out.println(additionOfTwoNumbersWithParameters(100,200));
        System.out.println(additionOfTwoNumbersWithParameters(1,2));
    }

    @Test
    public void test4() {
        int x = 10;
        int y = 20;

        System.out.println(10+20);
        System.out.println(x+y);
        System.out.println(additionOfTwoNumbersWithParameters(5,5)+ additionOfTwoNumbersWithParameters(10,10));
        System.out.println(x + additionOfTwoNumbersWithParameters(10,10));

        System.out.println(x + floatVar);
    }


    @Test
    public void test2() {
        System.out.println(additionOfTwoNumbersWithoutParameters());
    }

    @Test
    public void test() {
        System.out.println(x);
    }

    @Test
    public void test1 () {
        System.out.println(charVar2 + charVar3);
    }



}
