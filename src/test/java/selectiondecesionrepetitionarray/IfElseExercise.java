package selectiondecesionrepetitionarray;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class IfElseExercise {

    int calculationsAndActions(int num1, int num2, char sign) {
        if (sign == '+') {
            return num1 + num2;
        }
        if (sign == '-') {
            return num1 - num2;
        }
        if (sign == '*') {
            return num1 * num2;
        }
        if (sign == '/') {
            return num1 / num2;
        }
        if (sign == '/') {  //kako da go napravam ovoj del????
            if(num1 == 0);
            return 0;
        } else {
            System.out.println("This sign is not acceptable");
            return 0;
        }
    }

    @Test
    public void calculationsAndActionsTest(){
        assertEquals(10, calculationsAndActions(5, 5, '+'));
        assertEquals(15, calculationsAndActions(20, 5, '-'));
        assertEquals(25, calculationsAndActions(5, 5, '*'));
        assertEquals(20, calculationsAndActions(100, 5, '/'));
        assertEquals(0,calculationsAndActions(100, 0, '/'));


       /* assertEquals(25, calculationsAndActions(30, 5, '>'));*/
    }

}
