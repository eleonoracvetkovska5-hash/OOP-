package selectiondecesionrepetitionarray;

import org.junit.Test;

import static org.junit.Assert.*;

public class IfElseExercises {

    //check if a number is positive or negative
    public String positiveOrNegativeNumber(int num1) {
        if (num1 < 0) {
            return "This number is negative";
        } else if (num1 > 0) {
            return "This number is positive";
        } else {
            return "This number is zero, zero not acceptable";
        }
    }

    @Test
    public void positiveOrNegativeNumberTest() {
        assertEquals(positiveOrNegativeNumber(-15), "This number is negative");
        assertEquals(positiveOrNegativeNumber(0), "This number is zero, zero not acceptable");
        assertEquals(positiveOrNegativeNumber(5), "This number is positive");
    }


    //check if a person is allowed to vote 18+

    public String isAllowedToVote(int age) {
        if (age >= 18) {
            return "Allowed to vote";
        } else {
            return "Too young to vote";
        }
    }

    @Test
    public void isAllowedToVoteTest() {
        assertEquals(isAllowedToVote(17), "Too young to vote");
        assertEquals(isAllowedToVote(56), "Allowed to vote");
    }

//soglaska ili samoglaska

    public String vowelOrConsonant(char letter) {
        letter = Character.toLowerCase(letter);
        if (Character.isLetter(letter)) {
            if (letter == 'a' || letter == 'e' || letter == 'i' || letter == 'y' || letter == 'u' || letter == 'o') {
                return "This letter is a vowel";
            } else {
                return "This letter is a consonant";
            }
        } else {
            return "This is not acceptable";
        }
    }

    @Test
    public void vowelOrConsonantTest() {
        assertEquals(vowelOrConsonant('a'), "This letter is a vowel");
        assertEquals(vowelOrConsonant('b'), "This letter is a consonant");
        assertEquals(vowelOrConsonant('A'), "This letter is a vowel");
        assertEquals(vowelOrConsonant('?'), "This is not acceptable");
    }


    //check if a string is empty or not;
   /* public String isStringEmpty(String text) {
        if (text.isEmpty()) {
            return "String is empty";
        }
        else {
            return "String is not empty";
        }
    }

    @Test
    public void isStringEmptyTest(){
        assertEquals("String is empty", isStringEmpty(""));
    } */

    boolean isStringEmpty(String text) {
        if (text.isEmpty()) {
            return true;
        }
        else {
            return false;
        }
    }

    @Test
    public void isStringEmptyTest(){
        assertTrue("String is empty",isStringEmpty(""));
        assertFalse("String is empty",isStringEmpty("f"));
    }



}

