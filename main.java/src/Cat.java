public class Cat extends Pet {

    public Cat(String name, int speed) {
        super(name, speed);
    }

    
    @Override
    public void makeSound() {
        System.out.println(getName() + " says meow");
    }
}
