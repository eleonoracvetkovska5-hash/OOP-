package oopprinciples.electronicdevice;

public class Laptop extends ElectronicDevice {
    String haveCdRomOrNot;
    String typeOfKeyboard;

    public Laptop(String brand, String model, String color, String price, String haveCdRomOrNot, String typeOfKeyboard) {
        super(brand, model, color, price);
        this.haveCdRomOrNot = haveCdRomOrNot;
        this.typeOfKeyboard = typeOfKeyboard;
    }

    public Laptop() {

    }

    public void setHaveCdRomOrNot(String haveCdRomOrNot){
        this.haveCdRomOrNot = haveCdRomOrNot;
    }

    public void setTypeOfKeyboard(String typeOfKeyboard){
        this.typeOfKeyboard = typeOfKeyboard;
    }

    public String getHaveCdRomOrNot(){
        return haveCdRomOrNot;
    }

    public String getTypeOfKeyboard(){
        return typeOfKeyboard;
    }
    @Override
    public String unlockDevice(){
        return "The laptop " + brand + model + " is unlocked";
    }



}

