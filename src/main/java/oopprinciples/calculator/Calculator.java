package oopprinciples.calculator;

public class Calculator {

    int num1, num2;
   // private String message = "This is summary of two numbers";

    public Calculator(int num1, int num2){   //poln konstruktor koj odma dava vrednosti
        this.num1 = num1;
        this.num2 = num2;
    }

   public Calculator(){            //prazen konstruktor koj ni kreira objekt koijsto ke  ima prazni brojki koi mozeme podocna da gi setirame

    }

    //site seteri se void zosto nemaat potreba da cuvaat nekoja vrednost!
    public void setNum1(int num){
        this.num1 = num;
    }

    public void setNum2(int num){
        this.num2 = num;
    }

    //get metoda se koristi za validacija
    public int getNum1(){
        return num1;
    }

    public int getNum2(){
        return num2;
    }

    public int calculations(String sign){
        if (sign.equals("+")){
            return num1 + num2;
        } else if (sign.equals("-")){
            return num1 - num2;
        } else if (sign.equals("*")){
            return num1 * num2;
        } else if (sign.equals("/")){
            return num1 / num2;
        } else {
            System.out.println("please enter a sign that is +, -, /  or*");
            return 0;
        }
    }
 /*  public int sumOfTheNumbers(){
       System.out.println(message);
        return num1 + num2;
    } */

//static e za da zastedi memorija(ne zafaka memorija toa sto ke o piseme) i ne treba da se kreira objekt koga pri static.

    //primer za overloading (moment koga imame isto ime na poveke metodi koi imaat razlicen broj na prametri

    public int addition(int num1, int num2){
        return num1 + num2;
    }
    public int addition(int num1, int num2,int num3){
        return num1 + num2 + num3;
    }
    public int addition(int num1, int num2,int num3, int num4){
        return num1 + num2 + num3 + num4;
    }






}
