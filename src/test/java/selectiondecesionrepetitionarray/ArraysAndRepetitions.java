package selectiondecesionrepetitionarray;

import org.junit.Test;

import java.util.Arrays;

public class ArraysAndRepetitions {
    @Test
    public void arrays(){

        int[] arrayIntegers = new int[5];
        arrayIntegers[0] = 900;
        arrayIntegers[1] = 20;
        arrayIntegers[2] = 1000;
        arrayIntegers[3] = 999;
        arrayIntegers[4] = 1;


       int[] numbersForSorting = {5,2,1,4,3};
       char[] charsForSorting = {'a','b','c','d','e'};


        System.out.println("First number of the integer array ->  " + arrayIntegers[0]);
        System.out.println("Second number of the integer array ->  " + arrayIntegers[1]);
        System.out.println("Third number of the integer array ->  " + arrayIntegers[2]);
        System.out.println("Fourth number of the integer array ->  " + arrayIntegers[3]);
        System.out.println("Fifth number of the integer array ->  " + arrayIntegers[4]);

        String[] daysOfTheWeek = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sundat"};
        System.out.println("First day of the week -> " + daysOfTheWeek[0]);
        System.out.println("Second day of the week -> " + daysOfTheWeek[1]);
        System.out.println("Third day of the week -> " + daysOfTheWeek[2]);
        System.out.println("Fourth day of the week -> " + daysOfTheWeek[3]);
        System.out.println("Fifth day of the week -> " + daysOfTheWeek[4]);
        System.out.println("Sixth day of the week -> " + daysOfTheWeek[5]);
        System.out.println("Seventh day of the week -> " + daysOfTheWeek[6]);



        String[] daysOfTheWeekCopy = new String[10]; //copy of
        String[] workingDays; //range of
        String[] weekend; //range off
        String[] undefinedArray = new String[7]; //fill


//printing whole array with for loop
        for(int i = 0; i < 5; i++){
            System.out.println(arrayIntegers[i]);
        }
        for(int i = 0; i < 5; i++){ //ili i< 7 za site denovi. ako stavime poveke od 7 nema da bide
            System.out.println("for cycle days of the week array ->" + daysOfTheWeek[i]);
        }
        //i = 0, Monday, i++ e i +1, 0<7
        // i=1 tuesday i++ (i+1, i=2) 1<7
        //i=2 wednesday i++ (2+1, i=3) 2<7
        //[=3 thursday i++ (3+1, i=4) 3<7
        //i=4 friday i++ (4+1, i=5) 4<7
        // i=5 saturday i++ (5+1 i=6) 5<7
        //i=6 sunday i++ (6+1, i=7) 6<7
        //i=7 7-7 xxxxxxxxx

        //copy of array
        daysOfTheWeekCopy = Arrays.copyOf(daysOfTheWeek, 7);
        int lengthOfTheDaysOfTheDaysOfTheWeekArray = daysOfTheWeek.length;

        for(int i= 0; i < daysOfTheWeek.length ; i++ ){
            System.out.println("Copied array value -> " + daysOfTheWeekCopy[i]);
        }

        //copy of range
        workingDays = Arrays.copyOfRange(daysOfTheWeek, 0, 5);
        weekend = Arrays.copyOfRange(daysOfTheWeek, 5, 7);

        for(int i=0; i < workingDays.length ; i++){
            System.out.println("Working day => " + workingDays[i]);
        }

      /*  //fill
        Arrays.fill(undefinedArray, "Some value");

        for(int i = 0; 1 < undefinedArray.length; i++){
            System.out.println("Undefined array");
        } */  //stoi so */ zoso inaku ima loop vo printot!

        //sort
        Arrays.sort(numbersForSorting);
        Arrays.sort(charsForSorting);

        for(int i = 0; i < numbersForSorting.length; i++){
            System.out.println("sorted numbers array value => " + numbersForSorting[i]);
        }

        for (int i = 0; i < charsForSorting.length; i++){
            System.out.println("Sorted characters array value => " + charsForSorting[i]);
        }

    }


}
