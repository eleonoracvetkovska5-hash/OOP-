package oopprinciples.person;

public class Student extends Person{
    int idNumber;

    public Student(String name, String surname, String gender,int age,int idNumber){
        super(name, surname, gender, age);
        this.idNumber = idNumber;
    }

    public Student(){

    }

    public void setIdNumber(int idNumber){
        this.idNumber= idNumber;
    }

    public int getIdNumber(){
        return idNumber;
    }

    @Override
    public String idNumber(){
        return "This student personal ID is " + this.idNumber;
    }
}
