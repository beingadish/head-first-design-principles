package Ducks.behaviours.flying;

public class FlyNoWay implements FlyBehaviour {
    @Override
    public void fly() {
        System.out.println("Cannot Fly... No Wings :(");
    }
}
