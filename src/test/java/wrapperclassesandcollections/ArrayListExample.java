package wrapperclassesandcollections;

import org.junit.Test;


import java.util.ArrayList;

import static org.junit.Assert.*;

public class ArrayListExample {
    @Test
    public void arrayListExampleTest() {

        ArrayList<String> programmingLanguages = new ArrayList<>();
        ArrayList<String> emptyList = new ArrayList<>();


        programmingLanguages.add("Java");
        programmingLanguages.add("Python");
        programmingLanguages.add("C++");

        for (int i = 0; i < programmingLanguages.size(); i++) {
            System.out.println(programmingLanguages.get(i));
        }

        System.out.println("-------->");
        programmingLanguages.add(1, "JavaScript");
        for (int i = 0; i < programmingLanguages.size(); i++) {
            System.out.println(programmingLanguages.get(i));

        }

        System.out.println("Element of index 1: " + programmingLanguages.get(1));
        System.out.println("index of element javascript: " + programmingLanguages.indexOf("JavaScript"));

       assertEquals("JavaScript", programmingLanguages.get(1));
       assertEquals(1,programmingLanguages.indexOf("JavaScript"));

        System.out.println("-------->");
        programmingLanguages.set(3,"C#");


        for (int i = 0; i< programmingLanguages.size(); i++){
            System.out.println(programmingLanguages.get(i));
        }

        System.out.println("-------->");

        System.out.println("Size before removal: " + programmingLanguages.size());
        //programmingLanguages.remove(0); moze da se trga spored indeks i spored ime na element
        programmingLanguages.remove("JavaScript");
        System.out.println("Size after removal: "+ programmingLanguages.size());

        System.out.println("is programming list empty: " + programmingLanguages.isEmpty());
        System.out.println("is this list empty: " + emptyList.isEmpty());

        System.out.println("Does programmig language Java exists in the list " + programmingLanguages.contains("Java"));
        System.out.println("Does programmig language JavaScript exists in the list " + programmingLanguages.contains("JavaScript"));

        assertTrue(programmingLanguages.contains("Java"));
        assertFalse(programmingLanguages.contains("JavaScript"));


    }
}

