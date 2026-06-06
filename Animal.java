// This is the parent class for ALL animals

public class Animal {
    private String petname;
    private String petcolor;

    public Animal(String pname, String pcolor) {
        this.petname = pname;
        this.petcolor = pcolor;
    }

    public void showStats() {
        System.out.println("name is " + this.petname + "\n" + "color is " + this.petcolor);
    }

    public void makeSound() {
        System.out.println("I MAKE A GENERIC ANIMAL SOUND");
    }
}
