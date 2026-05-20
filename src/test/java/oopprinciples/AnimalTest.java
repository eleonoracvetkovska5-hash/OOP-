package oopprinciples;

import oopprinciples.animal.Bird;
import oopprinciples.animal.Dog;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AnimalTest {

    Bird bird1 = new Bird(10,"yellow","Bibi","parrot", "Rounded");
    Bird bird2 = new Bird();

    Dog dog1 = new Dog(7,"black", "Sharko", "Sharplaninec", true);
    Dog dog2 = new Dog();


    @Test
    public void testBirds(){
        assertEquals(10, bird1.getAge());
        assertEquals("yellow", bird1.getColor());
        assertEquals("Bibi", bird1.getName());
        assertEquals("parrot", bird1.getType());
        assertEquals("Rounded", bird1.getBeakType());

        System.out.println(bird1.eat());
        assertEquals("The Bird Bibi is eating", bird1.eat());


        bird2.setAge(5);
        bird2.setColor("pink");
        bird2.setName("Roza");
        bird2.setType("Lady");
        bird2.setBeakType("Straight");

        assertEquals(5, bird2.getAge());
        assertEquals("pink", bird2.getColor());
        assertEquals("Roza", bird2.getName());
        assertEquals("Lady", bird2.getType());
        assertEquals("Straight", bird2.getBeakType());

        assertEquals("The Bird Lady is eating", bird2.eat());

    }


    @Test
    public void DogTest(){
        assertEquals(7,dog1.getAge());
        assertEquals("black", dog1.getColor());
        assertEquals("Sharko", dog1.getName());
        assertEquals("Sharplaninec", dog1.getType());
        assertTrue(dog1.getIsTrained());

        assertEquals("The dog Sharko is eating", dog1.eat());

        dog2.setAge(2);
        dog2.setColor("grey");
        dog2.setName("Mile");
        dog2.setType("Labrador");
        dog2.setIsTrained(false);

        assertEquals(2,dog2.getAge());
        assertEquals("grey", dog2.getColor());
        assertEquals("Mile", dog2.getName());
        assertEquals("Labrador", dog2.getType());
        assertTrue(dog2.getIsTrained());
        assertEquals("The dog Mile is eating", dog2.eat()); //vidi so bojan zosto pagja!!!






    }
}
