public class Pet {

    // Encapsulation
    private String name;
    private int speed;

    // Constructor
    public Pet(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    // Getter
    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }
    // Setter
   public void setName(String name) {
    this.name = name;
    }

   //method to be overridden
    public void makeSound() {
        System.out.println(name + " makes a sound");
    }

    //method overloading
    public void run() {
        System.out.println(name + " is running");
    }

    public void run(String place) {
        System.out.println(name + " is running " + place);
    }

    public void showSpeed() {
        System.out.println(name + "'s speed is " + speed);
    }
}
