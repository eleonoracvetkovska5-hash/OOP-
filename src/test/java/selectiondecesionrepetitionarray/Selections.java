package selectiondecesionrepetitionarray;

import org.junit.Test;

import static org.junit.Assert.*;

public class Selections {

    String animalSelection(String animal){
        if(animal.equals("Dog")){
            System.out.println("This animal is a dog");
            return animal;
        }
        return animal;
    }
    @Test
    public void animalSelectionTest(){
        assertEquals("Dog",animalSelection("Dog"));
    }

    String isNumberEvenOrNot(int num){

        if(num %2 == 0){ //dali e paren ili um %2 !== 0 za neparen
            System.out.println("This number is even");
            return "even";
    } else {
            System.out.println("This number is odd");
            return "odd";
        }
    }

    boolean isNumberEven(int num){

        if(num %2 == 0){ //dali e paren ili um %2 !== 0 za neparen
            System.out.println("This number is even");
            return true;
        } else {
            System.out.println("This number is odd");
            return false;
        }
    }


    @Test
    public void isNumberEvenOrNotTest(){
        assertEquals("even",isNumberEvenOrNot(10));
        assertEquals("odd",isNumberEvenOrNot(11));

        assertTrue(isNumberEven(10));
        assertFalse(isNumberEven(11));
    }

    /*String animalSelection(String animal){
        if(animal.equals("Dog")){
            System.out.println("This animal is a dog");
            return animal;
        } else if(animal.equals("Cat"){
            System.out.println("This animal is a cat.");
            return animal;
        }else if(animal.equals("Elephant"){
            System.out.println("This animal is an Elephant.");
            return animal;
        }
        return animal;

    }*/

    String daysOfTheWeek(int day){

        if(day == 1){
            return "Monday";
        } else if(day == 2){
            return "Tuesday";
        } else if(day == 3){
            return "Wednesday";
        } else if(day == 4){
            return "Thursday";
        } else if(day == 5){
            return "Friday";
        }else if(day == 6){
            return "Saturday";
        } else if(day == 7){
            return "Sunday";
        } else {
            System.out.println("The number value must be from 1 to 7");
            return "Error";
        }
    }
    @Test
    public void daysOfTheWeekTest(){
        assertEquals("Monday", daysOfTheWeek(1));
        assertEquals("Tuesday", daysOfTheWeek(2));
        assertEquals("Wednesday", daysOfTheWeek(3));
        assertEquals("Thursday", daysOfTheWeek(4));
        assertEquals("Friday", daysOfTheWeek(5));
        assertEquals("Saturday", daysOfTheWeek(6));
        assertEquals("Sunday", daysOfTheWeek(7));

        assertEquals("error", daysOfTheWeek(8));
        assertEquals("error",daysOfTheWeek(0));
    }

    String addAbbreviationOfFormalTitle(String name, String gender, boolean isMarried){
        if(gender.equalsIgnoreCase("male")){
            return "Mr. " + name;
        } else if (gender.equalsIgnoreCase("female")) {
            if (isMarried == true){
                return "Mrs. " + name;
            } else {
                return "Ms. " + name;
            }
        } else {
            System.out.println("You need to enter either male or female for the gender value");
            return "Error";
        }
    }

    @Test
    public void addAbbreviationOfFormalTitleTest(){
       assertEquals("Mr. Martin", addAbbreviationOfFormalTitle("Martin", "male", true));
       assertEquals("Mrs. Simona", "female", true);
       assertEquals("Ms. Angela", "female", false);


    }














}
