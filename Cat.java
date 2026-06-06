public class Cat extends Animal {

    public Cat(String pname, String pcolor) {
        super(pname, pcolor);
    }

    @Override
    public void makeSound() {
        //super.makeSound();
        System.out.println("Meeeeooowwwww");
    }
}
