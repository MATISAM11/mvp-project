public class Main {

    public static void main(String[] args) {

       //objects
        Dog d = new Dog("scooby", 20);
        Cat c = new Cat("tom", 15);

       //polmorphism
        Pet p1 = d;
        Pet p2 = c;

  
        p1.makeSound();
        p2.makeSound();

        //method overloading
    
        d.run("in the park");

        c.run("around the house");

        d.showSpeed();

        d.setName("bob");

        c.showSpeed();

        c.setName("garfield");
        
        System.out.println(p1.getName() + " is a dog with speed " + p1.getSpeed() + "km/h");
        System.out.println(p2.getName() + " is a cat with speed " + p2.getSpeed() + "km/h");
    
    }
}