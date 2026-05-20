package operatorsandstrings;
import org.junit.Test;
import org.w3c.dom.ls.LSOutput;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class HomeworkOperatorsAndStrings {
    boolean boolMethod(){
        int num1= 10;
        int num2=20;
        return num1>num2;
    }
    @Test
    public void testBoolMethod(){
        System.out.println(boolMethod());
        assertTrue(10>20);
    }
    boolean boolMethod2(){
        int num1=10;
        int num2=20;;
        return num1==num2;
    }
    @Test
    public void testBoolMethod2(){
        System.out.println(boolMethod2());
        assertTrue(10==20);
    }

    boolean boolMethod3(){
        int num1=10;
        int num2=20;;
        return num1<num2;
    }
    @Test
    public void testBoolMethod3() {
        assertTrue(10 < 20);
    }

    String stringParameter (String parameter1, String parameter2, String paramSum){
        return parameter1 + parameter2;
    }

    @Test
    public void stringParameterTest(){
       String parameter1 = "CreaTiVe";
       String parameter2 = "huB";
       String paramSum = parameter1 + " " + parameter2;
        //System.out.println(paramSum.toUpperCase());

        assertEquals("CREATIVE HUB", paramSum.toUpperCase());
    }






}
