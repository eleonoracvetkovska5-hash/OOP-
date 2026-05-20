package oopprinciples.person;

import javax.naming.Name;

public class Person {
    String name, surname, gender;
    int age;

    public Person(String name, String surname, String gender, int age){
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.age = age;
    }

    public Person(){
    }

    public void setName(String name){
        this.name= name;
    }

    public void setSurname(String surname){
        this.surname= surname;
    }

    public void setGender(String gender){
        this.gender = gender;
    }

    public void setAge(int age){
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public String getSurname(){
        return surname;
    }

    public String getGender(){
        return gender;
    }

    public int getAge(){
        return age;
    }

    public String idNumber(){
        return "The ID number of the student is " + idNumber();
    }

}
