package operatorsandstrings;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

//arithmetic operations

public class OperatorsAndStrings {

    int additionOfTwoNumbersWithoutParameters() {
        int x = 10;
        int y = 20;

        return x + y;
    }

    int additionOfTwoNumbersWithParameters(int x, int y) {

        return x + y;
    }

    int substractionOfTwoNumbersWithoutParameters() {
        int x = 20;
        int y = 12;

        return x - y;

    }

    int substractionOfTwoNumbersWithParameters(int x, int y) {
        return x - y;
    }

    int multiplicatiOfTwoNumbersWithoutParams() {
        int x = 20;
        int y = 12;

        return x * y;
    }

    int divisionOfTwoNumbersWithoutParams() {
        int x = 20;
        int y = 12;

        return x / y;
    }

    int divisonOfTwoNumbersWithParams(int x, int y) {
        return x / y;
    }

    int multiplicationOfTwoNumbersWithParams(int x, int y) {
        return x * y;
    }

    boolean boolMethod() {
        return 10==10;
    }
      @Test
      public void boolMethodTest(){
          System.out.println(boolMethod());
      }

    @Test
    public void incrementDecrementTest(){
        int x= 10;

        System.out.println(x++);
    }

    @Test
    public void DecrementTest(){
        for(int i=10; i>0 ; i--)
            System.out.println("decrement" + i);
    }

    @Test
    public void IncrementTest(){
        for(int i=10; i<0 ; i++)
            System.out.println("increment" + i);
    }

    @Test
    public void test1() {
        int x = 10;
        System.out.println("Before increment" + x);

        x++;
        System.out.println("After increment" + x);

        x--;
        System.out.println("After decrement" + x);
    }

    int x= 10;
    @Test
    public void test15(){

            x += 5; //10 + 5

            assertEquals(15, x);

            x -= 5; //15-5

            assertEquals(10, x);

            x *= 5; //10*5

            assertEquals(50, x);

            x /= 5; //50/5

            assertEquals(10, x);

    }


    @Test
    public void comparisonOperatorstest(){
        int num1= 10;
        int num2= 10;
        int num3= 20;

        System.out.println(num1==num3);
    }
    @Test
    public void comparisonOperatorstest1() {
        int num1 = 10;
        int num2 = 10;
        int num3 = 20;

        System.out.println(num1 == num2);
        System.out.println(num1 != num2);
        System.out.println(num3 > num1);
        System.out.println(num1 < num3);
        System.out.println(num1 >= num2);
        System.out.println(num1 <= num3);
    }

    @Test
    public void assertTrueAndFalse() {
        int num1 = 10;
        int num2 = 10;
        int num3 = 20;

        assertTrue(num1 == num2);
        assertTrue(num1 == num2);
        assertTrue(num1 != num2); //not
        assertTrue(num3 > num1);
        assertTrue(num1 < num3);
        assertTrue(num1 >= num2);
        assertTrue(num1 <= num3);

    }
//dosredi so zagradite!!!

    @Test
    public void logicalOperatorsTest(){
        int num1 = 10;
        int num2 = 10;
        int num3 = 20;

        if(num1 == 10) {
            System.out.println("this text will be printed if num1 var has value 10");
        }
    }
//&& i, || ili

    @Test
    public void logicalOperatorsTest1(){
        int num1 = 10;
        int num2 = 10;
        int num3 = 20;

        if(num1 == 10 && num2 == 10) {
            System.out.println("this text will be printed if num1 var has value 10");
        }
    }

    @Test
    public void logicalOperatorsTest2(){
        int num1 = 10;
        int num2 = 10;
        int num3 = 20;

        if(num1 == 10 || num2 == 10) {
            System.out.println("this text will be printed if num1 var has value 10");
        }
    }

    @Test
    public void logicalOperatorsTest3(){
        int num1 = 10;
        int num2 = 10;
        int num3 = 20;

        if(num1 == 10 && num2 == 12) {
            System.out.println("this text will be printed if num1 var has value 10");
        }
    }

    @Test
    public void logicalOperatorsTest4(){
        int num1 = 10;
        int num2 = 10;
        int num3 = 20;

        if(num1 == 12 || num2 == 12) {
            System.out.println("this text will be printed if num1 var has value 10");
        }

        if(num1 != 20){
            System.out.println("number 1 doesn't have value 20");
        }
    }

    //STRING
    @Test
    public void stringText(){
        int x= 10;

        String academy = "Creative Hub 1515 !@#$RR"; //prazno messto  edel od stringot

        System.out.println(academy.length());
        assertEquals(24, academy.length());
    }

    @Test
    public void stringTest1() {
        String phrase = "Creative Hub 1515 !@#$RR";
        String phraseUpperCase = "CREATIVE HUB 123!@#";
        String phraseLowerCase = "creative hub 123!@#";

        System.out.println(phraseUpperCase.toLowerCase());
        System.out.println(phraseUpperCase.toUpperCase());
        assertEquals(3, phrase.indexOf('a'));
        assertEquals(phraseUpperCase, phraseLowerCase);
        assertTrue(phraseUpperCase.equalsIgnoreCase(phraseLowerCase));

        assertTrue(phraseLowerCase.equals(phraseUpperCase)); //pravi sporedba, ne e tocno i zatoa pagja.
        assertTrue(phraseLowerCase.equalsIgnoreCase(phraseUpperCase));
    }

    @Test
    public void stringTest2() {
        String phrase = "Creative Hub 123!@#";
        String phraseSame = "Creative Hub 123!@#";
        String phraseUpperCase = "CREATIVE HUB 123!@#";
        String phraseLowerCase = "creative hub 123!@#";

        assertEquals(19, phrase.length());

        assertEquals("CREATIVE HUB 123!@#", phraseLowerCase.toUpperCase());
        assertEquals("creative hub 123!@#", phraseUpperCase.toLowerCase());
        assertEquals(3, phrase.indexOf('a'));

        //assertTrue(phraseLowerCase.equals(phraseUpperCase)); //pravi sporedba, ne e tocno i zatoa pagja.
        assertTrue(phraseLowerCase.equalsIgnoreCase(phraseUpperCase));
        assertTrue(phrase.equals(phraseSame));
        assertTrue(phraseLowerCase.equalsIgnoreCase(phraseUpperCase));
    }

    //string e so "" , char e so ''

    //STRING CONCETINATION

    @Test
    public void test3(){
        int x = 10;
        int y = 20;
        int sum = x+y;
        String n = "10";
        String m = "10";

        System.out.println(x+y); //30
        System.out.println(m+n); // 1010
        System.out.println("This is the sum of x and y" + x+y);
        System.out.println("This is the sum of x and y" + sum);
        System.out.println("This is the sum of x and y" + " " + sum);
        System.out.println("This is the sum of x and y " + sum);

        String string1 = "Vera ciri";
        String string2 = "viri trena";

        System.out.println(string1 + string2);
        System.out.println(string1 + " " + string2);

        assertEquals("Vera ciri viri trena", string1 +" " + string2);

    }


}
