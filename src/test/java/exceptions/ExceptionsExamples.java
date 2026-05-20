package exceptions;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class ExceptionsExamples {

    @Test(expected = NullPointerException.class) //otkako go pisav expected testot pominuva, prethodno pagjase
    public void nullPointerException() {
        // int x= 10;
        // Integer y = 10; //raper klasa
        Integer age = null;

        String ageAsString;

        ageAsString = age.toString();

        System.out.println(ageAsString);
        assertNotNull(age);
    }

    @Test
    public void outOfBoundsException() {
        String[] daysOfTheWeek = {"Monday", "Tuesday", "Wednesday", "Thurday", "Friday", "Saturday", "Sunday"};

        try {
            System.out.println(daysOfTheWeek[10]);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(daysOfTheWeek[daysOfTheWeek.length - 1]);
        }
    }

    @Test
    public void nullPointerExceptionHandled() {

        Integer age = null; //probaj i so 10.

        String ageAsString;

        try {
            System.out.println("We are in a try block");
            ageAsString = age.toString(); //try blok sekogas ke bide izvrsen.
        } catch (NullPointerException e) {
            //catch blok go prenasocuva kodot za da ne padne app
            System.out.println("We are in a catch block");

            System.out.println("Exception message" + e.getMessage());
            System.out.println("Stack trace -> ");
            e.printStackTrace();

            age = 0;
            ageAsString = age.toString();
        }

        System.out.println(ageAsString);
        assertNotNull(ageAsString);
    }
}
