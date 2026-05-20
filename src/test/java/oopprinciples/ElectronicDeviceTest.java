package oopprinciples;

import oopprinciples.electronicdevice.Laptop;
import oopprinciples.electronicdevice.Smartphone;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ElectronicDeviceTest {
    Smartphone smartphone1 = new Smartphone("Samsung","Galaxy Zip","Grey","$225",2);
    Smartphone smartphone2 = new Smartphone();

    Laptop laptop1 = new Laptop("Lenovo","ThinkPad X13 Gen 3","Matte Black", "$1249","No CD Rom", "Backlit Chiclet Keyboard");
    Laptop laptop2 = new Laptop();



    @Test
    public void SmartphoneTest(){
        assertEquals("Samsung",smartphone1.getBrand());
        assertEquals("Galaxy Zip",smartphone1.getModel());
        assertEquals("Grey",smartphone1.getColor());
        assertEquals("$225",smartphone1.getPrice());
        assertEquals(2,smartphone1.getNumberOfSimCards());

        System.out.println("The smartphone " + smartphone1.getBrand() + smartphone1.getModel() + " is unlocked");

        assertEquals("The smartphone " + smartphone1.getBrand() + smartphone1.getModel() + " is unlocked",smartphone1.unlockDevice());

        smartphone2.setBrand("Huawei");
        smartphone2.setModel("P30 Lite");
        smartphone2.setColor("Black");
        smartphone2.setPrice("$125");
        smartphone2.setNumberOfSimCards(1);

        assertEquals("Huawei",smartphone2.getBrand());
        assertEquals("P30 Lite",smartphone2.getModel());
        assertEquals("Black", smartphone2.getColor());
        assertEquals("$125",smartphone2.getPrice());
        assertEquals(1,smartphone2.getNumberOfSimCards());

        System.out.println("The smartphone " + smartphone2.getBrand() + smartphone2.getModel() + " is unlocked");
        assertEquals("The smartphone " + smartphone2.getBrand() + smartphone2.getModel() + " is unlocked",smartphone2.unlockDevice());

    }

    @Test
    public void laptopTest(){
        assertEquals("Lenovo",laptop1.getBrand());
        assertEquals("ThinkPad X13 Gen 3",laptop1.getModel());
        assertEquals("Matte Black",laptop1.getColor());
        assertEquals("$1249", laptop1.getPrice());
        assertEquals("No CD Rom",laptop1.getHaveCdRomOrNot());
        assertEquals("Backlit Chiclet Keyboard", laptop1.getTypeOfKeyboard());

        System.out.println("The laptop " + laptop1.getBrand() + laptop1.getModel() + " is unlocked");
        assertEquals("The laptop " + laptop1.getBrand() + laptop1.getModel() + " is unlocked",laptop1.unlockDevice());


        laptop2.setBrand("HP");
        laptop2.setModel("Pavilion 15-eg3053cl");
        laptop2.setColor("Silver");
        laptop2.setPrice("$899");
        laptop2.setHaveCdRomOrNot("No CD Rom");
        laptop2.setTypeOfKeyboard("Standard Non-Backlit Keyboard");

        assertEquals("HP",laptop2.getBrand());
        assertEquals("Pavilion 15-eg3053cl",laptop2.getModel());
        assertEquals("Silver",laptop2.getColor());
        assertEquals("$899", laptop2.getPrice());
        assertEquals("No CD Rom",laptop2.getHaveCdRomOrNot());
        assertEquals("Standard Non-Backlit Keyboard", laptop2.getTypeOfKeyboard());

        System.out.println("The laptop " + laptop2.getBrand() + laptop2.getModel() + " is unlocked");
        assertEquals("The laptop " + laptop2.getBrand() + laptop2.getModel() + " is unlocked",laptop2.unlockDevice());


    }
}
