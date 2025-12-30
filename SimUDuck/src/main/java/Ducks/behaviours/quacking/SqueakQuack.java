package Ducks.behaviours.quacking;

public class SqueakQuack implements QuackBehaviour {
    @Override
    public void quack() {
        System.out.println("Squeak - Squeak");
    }
}
