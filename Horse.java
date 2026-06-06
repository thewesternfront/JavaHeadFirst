public class Horse extends Animal {

    public Horse(String pname, String pcolor) {
        super(pname, pcolor);
    }

    @Override
    public void makeSound() {
        //super.makeSound();
        System.out.println("Me hee hee hee hee");
    }
}
