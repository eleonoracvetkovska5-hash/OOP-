package oopprinciples.animal;

public class Bird extends Animal{
    String beakType;

    //super() metoda se koristi za da se povika konstruktorot na superklasata

    public Bird(int age, String color, String name, String type, String beakType){
        super(age, color, name, type);
        this.beakType = beakType;
    }

    public Bird(){

    }

    public void setBeakType(String beakType){
        this.beakType = beakType;
    }

    public String getBeakType(){
        return beakType;
    }

    //primer za override = se koristi za istiot metod so ist tip, sakame da ja dodefinirame metodata od superklasata vo subklasata
    @Override
    public String eat(){
        return "The bird " + name + " is eating";
    }
}
