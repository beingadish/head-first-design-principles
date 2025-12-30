package Ducks.behaviours.quacking;

public class MuteQuack implements QuackBehaviour {
    @Override
    public void quack() {
        // Cannot Quack/Squeak
        System.out.println("<< Silence >>");
    }
}
