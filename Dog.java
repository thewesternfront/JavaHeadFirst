public class Dog extends Animal{

    public Dog(String pname, String pcolor) {
        super(pname, pcolor);
    }

    @Override
    public void makeSound() {
        //super.makeSound();
        System.out.println("Aroooooooo");
    }
}
