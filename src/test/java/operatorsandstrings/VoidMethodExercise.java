package operatorsandstrings;

import org.junit.Test;

public class VoidMethodExercise {
   /*int a=10;
    int b=20;
    int c=2;

    void swapNumbers(){
        a=10;
        b=20;
        c='2';
    };
    @Test
    public void testswapNumbers(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(a*c);
        System.out.println(b/c);
    } /*

    */
    //skros utnata logika iako testot pominuva
    //tocnoto e vaka:

    void  swapNumbers2(int num1, int num2){
        int temp;

        System.out.println("Before swap -> num1:" + num1 +", num2: " +num2);

        temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("Before swap -> num1:" + num1 +", num2: " +num2);
    }
    @Test
    public void swapNumbers2test(){
        swapNumbers2(10,20);


    }

}