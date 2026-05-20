package selectiondecesionrepetitionarray;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class HomeworkScoreAndGrades {

    //grade score

    String HomeworkScoreAndGrades(int score){
        if(score >= 0 && score <= 100) {
            if (score >= 90 && score <= 100) {
                return "Your grade is 'A'";
            }
            if (score >= 80 && score <= 89) {
                return "Your grade is 'B'";
            }
            if (score >= 70 && score <= 79) {
                return "C";
            }
            if (score >= 60 && score <= 69) {
                return "D";
            }
            if (score >= 0 && score <= 59) {
                return "F";
            }
        }
        else {
            return "These are all the possible grades";
            }
        return "";
    }

    @Test
    public void HomeworkScoreAndHeightTest(){
        assertEquals(HomeworkScoreAndGrades(95), "Your grade is 'A'");
        assertEquals(HomeworkScoreAndGrades(85),"Your grade is 'B'" );
        assertEquals(HomeworkScoreAndGrades(75), "C");
        assertEquals(HomeworkScoreAndGrades(65),"D");
        assertEquals(HomeworkScoreAndGrades(55), "F");
        assertEquals(HomeworkScoreAndGrades(101),"These are all the possible grades");
        assertEquals(HomeworkScoreAndGrades(-1), "These are all the possible grades");
    }

    //height scale- 1-80 -> short, 81-180 -> medium height, 181-250-> tall
    String heightScale(int height){
        if(height >=1 && height <=250){
            if(height >=1 && height <=80){
                return "You are short";
            }
            if(height >=81 && height <=180){
                return "You are medium height";
            }
            if(height >=181 && height <=250){
                return "You are tall";
            }
        }
        else {
            return "these are all the possible heights";
        }
        return "";
    }
    @Test
    public void heightScaleTesst(){
        assertEquals(heightScale(25),"You are short" );
        assertEquals(heightScale(140),"You are medium height" );
        assertEquals(heightScale(220),"You are tall" );
        assertEquals(heightScale(-20),"these are all the possible heights" );
        assertEquals(heightScale(251),"these are all the possible heights");
    }






}
