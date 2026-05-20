package selectiondecesionrepetitionarray;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class Switch {
    String daysOfTheWeekSwitchCase(int day){
        switch (day){
            case 1:
                return "Monday";
            case 2:
                return "Tuesday";
            case 3:
                return "Wednesday";
            case 4:
                return "Thursday";
            case 5:
                return "Friday";
            case 6:
                return "Saturday";
            case 7:
                return "Sunday";
            default:
                return "Error";
        }
    }
    @Test
    public void daysOfTheWeekSwitchCaseTest(){
        assertEquals("Monday", daysOfTheWeekSwitchCase(1));
        assertEquals("Tuesday", daysOfTheWeekSwitchCase(2));
        assertEquals("Wednesday", daysOfTheWeekSwitchCase(3));
        assertEquals("Thursday", daysOfTheWeekSwitchCase(4));
        assertEquals("Friday", daysOfTheWeekSwitchCase(5));
        assertEquals("Saturday", daysOfTheWeekSwitchCase(6));
        assertEquals("Sunday", daysOfTheWeekSwitchCase(7));

        assertEquals("error", daysOfTheWeekSwitchCase(8));
        assertEquals("error",daysOfTheWeekSwitchCase(0));
    }














}
