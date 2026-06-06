// The Run Class that contains main()

public class MainRunner {
    public static void main(String[] args) {
        System.out.println("in the main runner class ...");

        /* ANIMALS */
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


        /* BOOKS */
        bookCreation();

        /* INTEGER and OBJECT ARRAYS */
        arrayCreation();
    }


    public static void arrayCreation() {
        Dog[] puppers = new Dog[7];
        puppers[0] = new Dog("Dog 0", "Black");
        puppers[1] = new Dog("Dog 1", "Brown");
        puppers[2] = new Dog("Dog 2", "Red");
        puppers[3] = new Dog("Dog 3", "Orange");
        puppers[4] = new Dog("Dog 4", "Yellow");
        puppers[5] = new Dog("Dog 5", "Green");
        puppers[6] = new Dog("Dog 6", "Blue");

        puppers[4].showStats();

        // Use this to interrogate array values
        Dog dog_pointer = null;
        // Set Dog tp [3]
        dog_pointer = puppers[3];
        // describe
        dog_pointer.showStats();
    }


    public static void bookCreation() {
        Book Sword_Of_Shannara = new Book("The Sword of Shannara", "Terry Brooks", "DnD Publishing", 280);
        Sword_Of_Shannara.describe();

        Book Elfstones_Of_Shannara = new Book("The Elfstones of Shannara", "Terry Brooks", "DnD Publishing", 300);
        Elfstones_Of_Shannara.describe();

        Book s = Sword_Of_Shannara;
        Book e = Elfstones_Of_Shannara;

        System.out.println(s.getTitle());
        System.out.println(e.getTitle());

        // Assign variable to object pointer
        Book tem = e;
        tem.describe();
    }

}
