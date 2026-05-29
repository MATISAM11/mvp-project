public class Dog extends Pet {

    public Dog(String name, int speed) {
        super(name, speed);
    }

   
    @Override
    public void makeSound() {
        System.out.println(getName() + " says woof");
    }
}
