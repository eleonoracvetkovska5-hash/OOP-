package selectiondecesionrepetitionarray;

import org.junit.Test;

import java.lang.reflect.Array;
import java.util.*;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class ArraysHomework {

    //task 3 ova ne e tocno

    public void Arrays() {

        int[] arraysIntegers = new int[10];
        arraysIntegers[0] = 1;
        arraysIntegers[1] = 2;
        arraysIntegers[2] = 3;
        arraysIntegers[3] = 4;
        arraysIntegers[4] = 5;
        arraysIntegers[5] = 6;
        arraysIntegers[6] = 7;
        arraysIntegers[7] = 8;
        arraysIntegers[8] = 9;
        arraysIntegers[9] = 10;

        System.out.println("The third member in the array is => "
                + thirdElementOfIntegerArray(arraysIntegers));
    }
//ova e tocno za task 3
    int thirdElementOfIntegerArray(int[] numberArray){

        return numberArray[2];
    }

    @Test
    public void thirdElementOfIntegerArrayTest(){
        int[] numbers = {2, 3, 8, 9, 65};

        assertEquals(8, thirdElementOfIntegerArray(numbers));
    }


    //task 4

    public int Maximum(){
        int[] sevenNumbers = new int[] {50,45,20,30,40};
        int max = sevenNumbers[0]; //pomosna varijabla


        for(int i= 0; i < sevenNumbers.length; i++ ){
            if (sevenNumbers[i] > max){
                max = sevenNumbers[i];
            }
        }
        return max;
    }

    @Test
    public void MaximumTest(){
        assertEquals(30,Maximum() );
    }

    //task 5

    public String Names() {
        String[] nameOfGirls = {"Marijana", "Angela", "Ana", "Elizabeta", "Iv", "Mimi", "Ivana"};
        String max = nameOfGirls[0];

        for (int i = 0; i < nameOfGirls.length; i++) {
            if (nameOfGirls[i].length() > max.length()) {
                max = nameOfGirls[i];
            }
        }
        return max;
    }
    @Test
    public void  nameOfGirlsTest(){
        assertEquals("Elizabeta", Names());
    }


    //calculate 4th, 5th, 6th element in array of 10 integers
    public int sumOfNumbers(int[] numbersArray){
        int sum = 0;
        for (int i = 3; i < 6; i++){
            sum = sum + numbersArray[i];
        }
        return sum;
    }

    //stefan vaka ja resi
    int sumOfFourthFitfthtSixhthNumbers(int[] numbers){
        return numbers[3]+ numbers[4] + numbers[5];
    }

    @Test
    public void sumOfFourthFitfthtSixhthNumbersTest(){
        int[] numbersArray = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        assertEquals(15,sumOfFourthFitfthtSixhthNumbers(numbersArray));
    }


    public int calculateNumbers(int[] numbersArray) {
        int sum = 0;
        int [] calculatingNumbers = Arrays.copyOfRange(numbersArray,3,6);
        sum = Arrays.stream(calculatingNumbers).sum();
        return sum;

    }

    @Test
    public void sumOfNumbersTest(){
        int[] number = {1, 2 , 3, 4, 5, 6, 7, 8, 9, 10};
        assertEquals(15, sumOfNumbers(number));
    }

    @Test
    public void calculateNumbersTest(){
        int[] number = {1, 2 , 3, 4, 5, 6, 7, 8, 9, 10};
        assertEquals(10,calculateNumbers(number));
    }

    //print the even numbers from an array

    public int[] evenNumbers(int[] allNumbersArray){
        return Arrays.stream(allNumbersArray).filter(x -> x % 2 == 0).toArray();
    }

    //od stefan:

    void printEvenNumbers(int[] numbers){
        for (int i = 0; i< numbers.length; i++){
            if ( numbers[i] % 2 == 0){
                System.out.println(numbers[i]);
            }
        }
    }
    @Test
    public void printEvenNumbersTest(){
        int[] numbersArray= {2, 5, 6, 15, 11, 21, 20};

        printEvenNumbers(numbersArray);
    }

    @Test
    public void evenNumbersTest(){
        int[] evenNumbersArray = {4, 5, 11, 13, 10};
        int[] numbers = {4,10};
        assertArrayEquals(numbers, evenNumbers(evenNumbersArray));
    }

    //print the multiplication table for 7

    public int[] multiplyBySeven(int[] allNumbers) {
        for (int i = 0; i<allNumbers.length; i++){
            allNumbers[i] = allNumbers[i] * 7;  //i+1=i++  i=i+1 <= i++
            // za i = 0 -> 7, 2, 3, 4...
            // za i = 1 -> 7, 14, 3, 4...

        }
        return allNumbers;
    }

    @Test
    public void multiplyBySevenTest() {
        int[] allNumbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] expectedNumbers = {7, 14, 21, 28, 35, 42, 49, 56, 63, 70};
        assertArrayEquals(expectedNumbers, multiplyBySeven(allNumbers));
    }
        //od stefan:
        void printMultiplicationTableForSeven(){
            for (int i = 1; i <= 10; i++){
                System.out.println(i + "* 7 = " + (i*7));
            }
        }

        @Test
        public void printMultiplicationTableForSevenTest(){
             printMultiplicationTableForSeven();
        }




    //print the repeated number
public int repeatedNumber(int[] repeatedNumberArray) {
        int sameNumber = repeatedNumberArray[0];
        for (int i = 0; i<repeatedNumberArray.length - 1; i++){ // int i =1 za da pocne da broi od vtoriot brooj zoso koga ke gi sporedi odma ke bide 1=1!!
            for(int j = i+1; j<repeatedNumberArray.length; j++ ){ //vo for proveruvame ihndex a vo for vrednosta
                if (repeatedNumberArray[i] == repeatedNumberArray[j]){
                    return repeatedNumberArray[i];
                }
            }
        }
        //1 2 3 3 4 e nizata pocnuva so 1 zoso e indeks , a ne so 2 ,toa e vrednosta!!!!!
    return -1;
}
@Test
    public void repeatedNumberTest(){
       int[] repeatedNumberArray ={1,2,3,4,3,5};
       assertEquals(3,repeatedNumber(repeatedNumberArray));
}

//od stefan:

    @Test
    public void repeatedNumberInArrayTest(){
        int[]numbersArray = {2,5, 6, 4, 5};

        for (int i = 0; i < numbersArray.length - 1; i++){ //raboti i bez -1
            for (int j= i+1; j < numbersArray.length; j++){
                if(numbersArray[i] == numbersArray[j]) {
                    System.out.println("Repeated number in the array is: " + numbersArray[i]);
                }
            }
        }
    } // cycle 1: i = 0 (2) compare j=i 2=5 ne, j=2 2=6 ne, j=3 2=4 ne, j=4 2==5 ne, ne se printa nisto, posle doaga i++ odime na vtor ciklus
    //cycle 2: i=1(5) compare 5==6 ne, j=2 5==4 ne, j=4 5==5 da, print 5  pa posle i++
    //cycle 3: i= 2(6) compare j=3 6==4 ne, j=4 6==5 ne pa i++
    //cycle 4: i = 3, compare j=4 4==5 ne e isto i zavrsuva.
    //cycle 5: i= 4(5) compare j=5

//count the number of vowels in a string note: doesn't need an array

    public int numberOfVowels(String text){

        char[] vowels = {'a', 'e', 'o', 'i', 'y', 'u'};
        text = text.toLowerCase();

        char[] textCharArray = text.toCharArray();

        int counterOfVowels = 0; //counter mi e number of vowels

        for (int i = 0; i < vowels.length; i++){
            for (int j = 0; j < textCharArray.length; j++) {
                if (vowels[i] == textCharArray[j]) {
                    counterOfVowels++; // counter = counter + 1
                }
            }
        }

        return counterOfVowels;
    }
@Test
    public void numberOfVowelsTest(){
        String text = "Bojan e ubav";
        assertEquals(2,numberOfVowels(text));

}
//od stefan:
    int howManyValues(String text){
        int vowelCount = 0;
        text = text.toLowerCase();

        for (int i =0; i < text.length(); i++){
            char character = text.charAt(i);
            if (character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u' || character == 'y'){
                vowelCount++; //increment e ova, go zgolemuva brojot na samoglaski sto sme gi nasle
            }
        }
        return vowelCount;
    }
    @Test
    public void howManyValuesTest(){
        assertEquals(1,howManyValues("String"));
    }








}
