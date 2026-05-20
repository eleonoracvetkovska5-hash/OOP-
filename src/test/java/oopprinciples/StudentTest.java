package oopprinciples;

import oopprinciples.person.Person;
import oopprinciples.person.Student;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class StudentTest {
    Student student1 = new Student("Milena","Milenkovska","female",39,17998);
    Student student2 = new Student();

    @Test
    public void studentTest(){
        assertEquals("Milena",student1.getName());
        assertEquals("Milenkovska", student1.getSurname());
        assertEquals("female", student1.getGender());
        assertEquals(39,student1.getAge());
        assertEquals(17998,student1.getIdNumber());


        System.out.println(student1.getIdNumber());
        assertEquals("This student personal ID is " + student1.getIdNumber(),student1.idNumber());

        student2.setName("Ana");
        student2.setSurname("Bikova");
        student2.setGender("female");
        student2.setAge(25);
        student2.setIdNumber(18229);

        assertEquals("Ana",student2.getName());
        assertEquals("Bikova", student2.getSurname());
        assertEquals("female", student2.getGender());
        assertEquals(25,student2.getAge());
        assertEquals(18229,student2.getIdNumber());

        System.out.println(student2.getIdNumber());
        assertEquals("This student personal ID is " + student2.getIdNumber(),student2.idNumber());

    }
}
