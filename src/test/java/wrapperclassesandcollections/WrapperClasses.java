package wrapperclassesandcollections;

import org.junit.Test;

import static org.junit.Assert.*;

public class WrapperClasses {

    @Test
    public void wrapperClassesObjects(){

        int intVar = 10;
        int intVar1 = 10;
        Integer intAsObject = 10;
        Integer intAsObject1 = 20;
        Integer intAsObject2 = 10;

        Long longAsObject;
        Short shortAsObject;
        Byte byteAsObject;
        Double doubleAsObject;
        Float floatAsObject;

        char charVar = 'a';
        Character charAsObject;
        Character charAsObject1 = 'a';
        Character charAsObject2 = 'A';
        Character charAsObject3 = '5';
        Character charAsObject4 = ' ';


        Boolean boolAsObject;
        Boolean boolAsObject1;
        Boolean boolAsObject2;


        String academy = "Creative Hub";
        String string1 = "Apple";
        String string2 = "Apple";

        String num1 = "10";
        String num2 = "20";


//charAt
        assertEquals('a', academy.charAt(3));

        //parseInt- pretvora string vo int
        System.out.println(num1 + num2); //gi konkatinira
        System.out.println(Integer.parseInt(num1) + Integer.parseInt(num2));

        assertEquals("1020",num1 + num2);
        assertEquals(30,Integer.parseInt(num1)+Integer.parseInt(num2));

        //compare to>>
        assertTrue(intVar == intVar1); //za primitivni data types, a wrapper klasi(broevi) gi printame i so aserti>>

        System.out.println("Comparison of 2 integer objects: " + intAsObject.compareTo(intAsObject1));
        System.out.println("Comparison of 2 integer objects: " + intAsObject.compareTo(intAsObject2));
        System.out.println("Comparison of 2 integer objects: " + intAsObject1.compareTo(intAsObject1));

        assertEquals(-1,intAsObject.compareTo(intAsObject1));
        assertEquals(0,intAsObject.compareTo(intAsObject2));
        assertEquals(1,intAsObject1.compareTo(intAsObject));

        System.out.println("Comparison of 2 strings: " + academy.compareTo(string1));
        System.out.println("Comparison of 2 strings: " + string1.compareTo(academy));
        System.out.println("Comparison of 2 strings: " + string1.compareTo(string2));

        assertEquals(2,academy.compareTo(string1));
        assertEquals(0,string1.compareTo(string2));
        assertEquals(-2,string1.compareTo(academy));

/*Character charAsObject1 = 'a';
        Character charAsObject2 = 'A';
        Character charAsObject3 = '5';
        Character charAsObject4 = ' ';*/

        assertTrue(Character.isLowerCase(charAsObject1));
        assertFalse(Character.isUpperCase(charAsObject1));

        assertTrue(Character.isUpperCase(charAsObject2));
        assertFalse(Character.isLowerCase(charAsObject2));

        assertTrue(Character.isDigit(charAsObject3));
        assertFalse(Character.isDigit(charAsObject2));

        assertTrue(Character.isLetter(charAsObject1));
        assertTrue(Character.isLetter(charAsObject2));
        assertFalse(Character.isLetter(charAsObject3));

        assertTrue(Character.isSpaceChar(charAsObject4));
        assertFalse(Character.isSpaceChar(charAsObject1));

        //kako da proveri deka devetiot indeks ni e space char
        assertTrue(Character.isSpaceChar(academy.charAt(8)));

        //valueOf za boolean

        String boolFalse = "false";
        String boolTrue = "true";
        String randomBool1 = "truee";

        boolAsObject = Boolean.valueOf(boolFalse);
        boolAsObject1 = Boolean.valueOf(boolTrue);
        boolAsObject2 = Boolean.valueOf(randomBool1);

        System.out.println(boolAsObject);
        System.out.println(boolAsObject1);
        System.out.println("--->> " + boolAsObject2);

        assertFalse(boolAsObject);
        assertTrue(boolAsObject1);
        assertFalse(boolAsObject2);

       // vo kolekcii/listi se cuvaat objekti
        //ja koristime ArrayList *dynamic array-based



















    }
}
