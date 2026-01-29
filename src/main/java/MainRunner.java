// The Run Class that contains main()

public class MainRunner {
    public static void main(String[] args){
        System.out.println("in the main runner class ...");

        Animal myanimal = new Animal("Troy", "Blue");
        myanimal.showStats();
        myanimal.makeSound();

        Horse palamino = new Horse("Kentucky Kernel", "Palamino");
        palamino.showStats();
        palamino.makeSound();

        Cat Siamese = new Cat("Blackie", "black");
        Siamese.showStats();
        Siamese.makeSound();

        Dog Shepherd = new Dog("Boofis", "Yellow");
        Shepherd.showStats();
        Shepherd.makeSound();
    }

}
