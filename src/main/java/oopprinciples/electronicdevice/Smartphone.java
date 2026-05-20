package oopprinciples.electronicdevice;

public class Smartphone extends ElectronicDevice{
    int numberOfSimCards;

    public Smartphone(String brand, String model, String color, String price, int numberOfSimCards){
        super(brand, model, color, price);
        this.numberOfSimCards = numberOfSimCards;
    }

    public Smartphone(){

    }

    public void setNumberOfSimCards(int numberOfSimCards){
        this.numberOfSimCards = numberOfSimCards;
    }

    public int getNumberOfSimCards(){
        return numberOfSimCards;
    }

    @Override
    public String unlockDevice(){
        return "The smartphone " + brand + model + " is unlocked";
    }
}
