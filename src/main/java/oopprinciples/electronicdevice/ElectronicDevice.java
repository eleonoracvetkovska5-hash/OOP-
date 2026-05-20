package oopprinciples.electronicdevice;

import java.awt.font.ShapeGraphicAttribute;

public class ElectronicDevice {
    String brand,model, color,price;


    public ElectronicDevice(String brand, String model, String color, String price){
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
    }

    public ElectronicDevice(){

    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public void setModel(String model){
        this.model = model;
    }
    public void setColor(String color){
        this.color = color;
    }
    public void setPrice(String price){
        this.price = price;
    }

    public String getBrand(){
        return brand;
    }
    public String getModel(){
        return model;
    }
    public String getColor(){
        return color;
    }
    public String getPrice(){
        return price;
    }

    public String unlockDevice(){
        return "The smartphone " + brand + model + " is unlocked";
    }
}


